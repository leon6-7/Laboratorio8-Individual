/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio8.GUI;
import java.awt.*;
import javax.swing.*;

/**
 *
 * @author Abril
 */
public class VentanaPrincipal extends JFrame{
   
    private Font defFont = new Font("Georgia", Font.BOLD, 24);
    private Font subFont = new Font("Georgia", Font.PLAIN, 14);
    
    private JPanel contenedor = new JPanel();
    private JPanel left, right;
    public VentanaPrincipal(){
        this.setSize(800,500);
        this.add(contenedor);
        
    GridBagLayout s = new GridBagLayout();
    GridBagConstraints gbc = new GridBagConstraints();
    contenedor.setLayout(s);
    contenedor.setOpaque(true);
    contenedor.setBackground(Color.GRAY);
    
    gbc.gridx=0;
    gbc.gridy=0;
    
    gbc.weightx=1;
    gbc.anchor=GridBagConstraints.WEST;
    JLabel titulo = new JLabel("Reproductor De Musica");
    titulo.setFont(defFont);
    contenedor.add(titulo, gbc);
    
    
    
    gbc.gridy++;
    gbc.weightx=0;
    gbc.anchor=GridBagConstraints.CENTER;
    left = new JPanel();
    contenedor.add(left, gbc);
    crearLeft();
   
    gbc.gridx++;
    right = new JPanel();
    contenedor.add(right, gbc);
    crearRight();
    s.setConstraints(contenedor, gbc);
    }
    
    public void crearLeft(){

        GridBagLayout s = new GridBagLayout();
        GridBagConstraints gbc = new GridBagConstraints();
        left.setLayout(s);
        left.setOpaque(false);
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.insets = new Insets(8, 10, 8, 10);
                
        gbc.gridy++;
        JPanel img = new JPanel();
        img.setPreferredSize(new Dimension (300,300));
        img.setOpaque(true);
        img.setBackground(Color.white);
        left.add(img, gbc);
        
        gbc.gridy++;
        JProgressBar dur = new JProgressBar();
        dur.setPreferredSize(new Dimension(200, 10));
        dur.setBackground(Color.black);   
        left.add(dur, gbc);
        gbc.gridy++;
        gbc.weightx = 1.0; 
        gbc.anchor = GridBagConstraints.WEST; 
        JLabel duration = new JLabel("0:00");
        left.add(duration, gbc);
        
        gbc.gridy++;
        gbc.weightx=0;
        gbc.anchor=GridBagConstraints.CENTER;
        JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        controlsPanel.setOpaque(false);

        JButton play = new JButton("Play");
        play.setPreferredSize(new Dimension(70, 30));

        JButton stop = new JButton("Stop");
        stop.setPreferredSize(new Dimension(70, 30));

        JButton skip = new JButton("Skip");
        skip.setPreferredSize(new Dimension(70, 30));

        controlsPanel.add(play);
        controlsPanel.add(stop);
        controlsPanel.add(skip);

        left.add(controlsPanel, gbc);
                
        s.setConstraints(left, gbc);

    }
     public void crearRight(){

        GridBagLayout s = new GridBagLayout();
        GridBagConstraints gbc = new GridBagConstraints();
        right.setLayout(s);
        right.setOpaque(false);
        gbc.gridx=0;
        gbc.gridy=0;
        gbc.insets = new Insets(8, 10, 8, 10);

        JLabel tit = new JLabel("Reproductor de Musica");
        tit.setFont(defFont);
        tit.setHorizontalAlignment(SwingConstants.RIGHT);

        right.add(tit, gbc);
                
        s.setConstraints(right, gbc);

    }
}
