package laboratorio8.GUI;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import laboratorio8.Modelo.*;
import laboratorio8.Control.Reproductor;
import laboratorio8.persistencia.Archivos;

public class VentanaPrincipal extends JFrame {
    private ListaReproduccion lista;
    private final Archivos archivo = new Archivos();
    private final Reproductor reproductor = new Reproductor();
    private JLabel estado, contador, ayuda;
    private JButton select, remove;
    private boolean reproduciendo;

    private JPanel contenedor = new JPanel(new GridBagLayout());
    private JPanel left, right;
    private JLabel img, duration, nombre, detalles;
    private JProgressBar dur;
    private DefaultListModel<Cancion> modelo = new DefaultListModel<>();
    private JList<Cancion> canciones = new JList<>(modelo);
    private JButton play, pause, stop;
    private Timer timer;
    private boolean archivoDisponible = true;

    public VentanaPrincipal() {
        setTitle("Reproductor de Musica");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 510);
        setMinimumSize(new Dimension(760, 490));
        setLocationRelativeTo(null);
        add(contenedor);
        
        contenedor.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel titulo = new JLabel("Reproductor de música");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 20f));
        
        contenedor.add(titulo, gbc);

        gbc.gridy++;
        gbc.gridwidth = 1;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        left = new JPanel();
        contenedor.add(left, gbc);
        crearLeft();

        gbc.gridx++;
        right = new JPanel();
        contenedor.add(right, gbc);
        crearRight();

        try {
            lista = archivo.cargar();
        } catch (IOException e) {
            lista = new ListaReproduccion();
            archivoDisponible = false;
            error("No se pudo cargar canciones.dat. No se modificara el archivo.", e);
        }
        actualizarLista();
        mostrarCancion(null);
        timer = new Timer(200, e -> actualizarProgreso());
        timer.start();
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                timer.stop();
                reproductor.liberar();
            }
        });
    }

    public void crearLeft() {
        left.setLayout(new GridBagLayout());
        

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(4, 10, 4, 10);

        estado = new JLabel("Sin canción", SwingConstants.CENTER);
        left.add(estado, gbc);
        gbc.gridy++;
        img = new JLabel("Sin imagen", SwingConstants.CENTER);

        img.setPreferredSize(new Dimension(240, 240));
        img.setOpaque(true);
        img.setBackground(new Color(225, 230, 240));
        left.add(img, gbc);

        gbc.gridy++;
        nombre = new JLabel("Sin cancion seleccionada");
        nombre.setFont(nombre.getFont().deriveFont(Font.BOLD));
        nombre.setPreferredSize(new Dimension(280, 22));
        nombre.setHorizontalAlignment(SwingConstants.CENTER);
        left.add(nombre, gbc);

        gbc.gridy++;
        detalles = new JLabel(" ");
        detalles.setPreferredSize(new Dimension(280, 22));
        detalles.setHorizontalAlignment(SwingConstants.CENTER);
        left.add(detalles, gbc);

        gbc.gridy++;
        gbc.fill = GridBagConstraints.HORIZONTAL; 
        dur = new JProgressBar(0, 1000);
        dur.setPreferredSize(new Dimension(240, 15));
        dur.setMinimumSize(new Dimension(240, 15));
        dur.setStringPainted(false);
        left.add(dur, gbc);
        
        gbc.fill = GridBagConstraints.NONE;  
        gbc.gridy++;
        duration = new JLabel("0:00 / 0:00");
        left.add(duration, gbc);

        gbc.gridy++;
        JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        controlsPanel.setOpaque(false);
        play = new JButton("Play");
        pause = new JButton("Pause");
        stop = new JButton("Stop");
        play.addActionListener(e -> reproducir());
        pause.addActionListener(e -> {
            reproductor.pause();
            reproduciendo = false;
            estado.setText("En pausa");
            actualizarProgreso();
        });
        stop.addActionListener(e -> {
            reproductor.stop();
            reproduciendo = false;
            estado.setText("Detenida");
            actualizarProgreso();
        });
        controlsPanel.add(play);
        controlsPanel.add(pause);
        controlsPanel.add(stop);
        left.add(controlsPanel, gbc);
    }

    public void crearRight() {
        right.setLayout(new GridBagLayout());
        
        JLabel tituloLista = new JLabel("Lista de reproducción");
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;

        right.add(tituloLista, gbc);
        gbc.gridy++;
        contador = new JLabel("0 canciones");
        right.add(contador, gbc);

        gbc.gridy++;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        canciones.setBackground(Color.WHITE);
        canciones.setFixedCellHeight(24);
        
        // PARA QUE SE DETECTE UN DOBLE CLICK Y SE PUEDA REPROUDCIR LA CANCION
        canciones.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int i = canciones.locationToIndex(e.getPoint());
                if (e.getClickCount() == 2 && i >= 0 && canciones.getCellBounds(i, i).contains(e.getPoint())) {
                    seleccionarCancion();
                    if (reproductor.getActual() == canciones.getSelectedValue()) reproducir();
                }
            }
        });
        canciones.addListSelectionListener(e -> actualizarBotones());
        canciones.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(canciones);
        scroll.setPreferredSize(new Dimension(350, 245));
        right.add(scroll, gbc);

        gbc.gridy++;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        botones.setOpaque(false);
        JButton add = new JButton("Add");
        select = new JButton("Select");
        remove = new JButton("Remove");
        add.addActionListener(e -> agregarCancion());
        select.addActionListener(e -> seleccionarCancion());
        remove.addActionListener(e -> eliminarCancion());
        botones.add(add);
        botones.add(select);
        botones.add(remove);
        right.add(botones, gbc);
        gbc.gridy++;
        ayuda = new JLabel("Agrega una canción para comenzar.");
        right.add(ayuda, gbc);
        actualizarBotones();
    }

    private void agregarCancion() {
        if (!archivoDisponible) {
            JOptionPane.showMessageDialog(this, "El archivo de canciones no esta disponible.");
            return;
        }
        JFileChooser selector = new JFileChooser();
        selector.setFileFilter(new FileNameExtensionFilter("Audio WAV, AIFF, AU", "wav", "aiff", "aif", "au"));
        if (selector.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        File audio = selector.getSelectedFile();

        try {
            double segundos = Reproductor.duracion(audio);
            if (!Double.isFinite(segundos) || segundos <= 0) {
                throw new IOException("Duracion de audio invalida");
            }
            JTextField campoNombre = new JTextField(audio.getName());
            JTextField campoArtista = new JTextField();
            JTextField campoGenero = new JTextField();
            JPanel datos = new JPanel(new GridLayout(3, 2, 8, 8));
            datos.add(new JLabel("Nombre:"));
            datos.add(campoNombre);
            datos.add(new JLabel("Artista:"));
            datos.add(campoArtista);
            datos.add(new JLabel("Genero:"));
            datos.add(campoGenero);
            
            if(JOptionPane.showConfirmDialog(this, datos,
                    "Datos de la cancion", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION){
                return;
            }
            
            String n = campoNombre.getText().trim();
            String a = campoArtista.getText().trim();
            String g = campoGenero.getText().trim();
            
            if(n.isEmpty() || a.isEmpty() || g.isEmpty()){
                JOptionPane.showMessageDialog(this, "Complete todos los datos.");
                return;
            }
            JFileChooser portada = new JFileChooser();
            portada.setDialogTitle("Seleccione la imagen de la cancion");
            portada.setFileFilter(new FileNameExtensionFilter("Imagenes", "png", "jpg", "jpeg", "gif"));
            if (portada.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
            File imagen = portada.getSelectedFile();
            if (new ImageIcon(imagen.getAbsolutePath()).getIconWidth() <= 0) {
                throw new IOException("Imagen invalida");
            }
            lista.agregar(new Cancion(n, a, segundos, imagen.getAbsolutePath(), g, audio.getAbsolutePath()));
            try {
                archivo.guardar(lista);
            } catch (IOException e) {
                lista.eliminar(lista.getCantidad() - 1);
                throw e;
            }
            actualizarLista();
            canciones.setSelectedIndex(lista.getCantidad() - 1);
        } catch (Exception e) {
            error("No se pudo agregar la cancion.", e);
        }
    }

    private void seleccionarCancion() {
        int i = canciones.getSelectedIndex();
        if (i < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una cancion de la lista.");
            return;
        }
        try {
            Cancion c = lista.seleccionar(i);
            if (reproductor.getActual() != c) {
                reproduciendo = false;
                reproductor.seleccionar(c);
            }
            mostrarCancion(c);
        } catch (Exception e) {
            mostrarCancion(reproductor.getActual());
            error("No se pudo abrir la cancion.", e);
        }
    }

    private void reproducir() {
        Cancion seleccion = canciones.getSelectedValue();
        if (seleccion != null && seleccion != reproductor.getActual()) {
            seleccionarCancion();
            if (reproductor.getActual() != seleccion) return;
        }
        reproductor.play();
        if (reproductor.getActual() != null) {
            reproduciendo = true;
            estado.setText("Reproduciendo");
            actualizarProgreso();
        }
    }

    private void eliminarCancion() {
        int i = canciones.getSelectedIndex();
        if (i < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una cancion de la lista.");
            return;
        }
        if (!archivoDisponible) return;
        Cancion c = lista.seleccionar(i);
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar " + c.getNombre() + " de la lista?",
                "Eliminar canción", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        ListaReproduccion nueva = new ListaReproduccion();
        for (int j = 0; j < lista.getCantidad(); j++) {
            if (j != i) nueva.agregar(lista.seleccionar(j));
        }
        try {
            archivo.guardar(nueva);
            lista.eliminar(i);
            if (reproductor.getActual() == c) {
                reproductor.liberar();
                mostrarCancion(null);
            }
            actualizarLista();
        } catch (IOException e) {
            error("No se pudo eliminar la cancion.", e);
        }
    }

    private void actualizarLista() {
        modelo.clear();
        for (int i = 0; i < lista.getCantidad(); i++) {
            modelo.addElement(lista.seleccionar(i));
        }
        contador.setText(lista.getCantidad() + (lista.getCantidad() == 1 ? " canción" : " canciones"));
        ayuda.setText(lista.getCantidad() == 0 ? "Agrega una canción para comenzar." : "Select para cargar o Play para reproducir");
        actualizarBotones();
    }

    private void mostrarCancion(Cancion c) {
        img.setIcon(null);
        img.setText("Sin imagen");
        if (c == null) reproduciendo = false;
        estado.setText(c == null ? "Sin canción" : reproduciendo ? "Reproduciendo" : "Lista para reproducir");
        nombre.setText(c == null ? "Sin cancion seleccionada" : c.getNombre());
        detalles.setText(c == null ? " " : c.getArtista() + " - " + c.getGenero());
        if (c != null) {
            ImageIcon icono = new ImageIcon(c.getImagen());
            if (icono.getIconWidth() > 0 && icono.getIconHeight() > 0) {
                double escala = Math.min(240.0 / icono.getIconWidth(), 240.0 / icono.getIconHeight());
                Image imagen = icono.getImage().getScaledInstance(
                        Math.max(1, (int)(icono.getIconWidth() * escala)),
                        Math.max(1, (int)(icono.getIconHeight() * escala)), Image.SCALE_SMOOTH);
                img.setText("");
                img.setIcon(new ImageIcon(imagen));
            }
        }
        nombre.setToolTipText(c == null ? null : c.getNombre());
        detalles.setToolTipText(c == null ? null : c.getArtista() + " - " + c.getGenero());
        canciones.repaint();
        actualizarProgreso();
    }

    private void actualizarProgreso() {
        
        Cancion c = reproductor.getActual();
        double total = c == null ? 0 : c.getDuracion();
        double fraccion = reproductor.fraccion();
        double actual = fraccion * total;   
        dur.setValue((int) Math.round(fraccion * 1000));
        duration.setText(formato(actual) + " / " + formato(total));
        
        if(reproduciendo && total > 0 && actual >= total - 0.02 && !reproductor.estaReproduciendo()){
            reproduciendo = false;
            estado.setText("Finalizada");
            
        }
        
        play.setEnabled((c != null && !reproduciendo) || (canciones.getSelectedValue() != null && canciones.getSelectedValue() != c));
        pause.setEnabled(c != null && reproduciendo);
        stop.setEnabled(c != null && (reproduciendo || actual > 0));
    }

    private void actualizarBotones() {
        boolean seleccionado = canciones.getSelectedIndex() >= 0;
        if(play != null){
            play.setEnabled((reproductor.getActual() != null && !reproduciendo) || (seleccionado && canciones.getSelectedValue() != reproductor.getActual()));
        }
        
        if(select != null){
            select.setEnabled(seleccionado);
        }
        
        if(remove != null){
            remove.setEnabled(seleccionado && archivoDisponible);
        }
    }

    private String formato(double segundos) {
        
        int tiempo = (int) segundos;
        return String.format("%d:%02d", tiempo / 60, tiempo % 60);
    }

    private void error(String mensaje, Exception e){
        JOptionPane.showMessageDialog(this, mensaje + "\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
