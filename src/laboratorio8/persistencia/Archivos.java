/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio8.persistencia;
import laboratorio8.Modelo.ListaReproduccion;
import laboratorio8.Modelo.Cancion;
import java.io.RandomAccessFile;
import java.io.File;
import java.io.IOException;

/**
 *
 * @author Abril
 */
public class Archivos {
    private final File ruta = new File("canciones.dat");
    public void guardar(ListaReproduccion lista) throws IOException {
        try (RandomAccessFile archivo = new RandomAccessFile(ruta, "rw")) {
            archivo.seek(0);
            archivo.writeInt(lista.getCantidad());
            for (int i = 0; i < lista.getCantidad(); i++) {
                Cancion c = lista.seleccionar(i);
                archivo.writeUTF(c.getNombre());
                archivo.writeUTF(c.getArtista());
                archivo.writeDouble(c.getDuracion());
                archivo.writeUTF(c.getImagen());
                archivo.writeUTF(c.getGenero());
                archivo.writeUTF(c.getRuta());
            }
            archivo.setLength(archivo.getFilePointer());
        }
    }
    public ListaReproduccion cargar() throws IOException {
        ListaReproduccion lista = new ListaReproduccion();
        if (!ruta.exists()) {
            return lista;
        }
        try(RandomAccessFile archivo = new RandomAccessFile(ruta, "r")){
            if (archivo.length() == 0) return lista;
            int cantidad = archivo.readInt();
            
            if (cantidad < 0 || cantidad > 100000){
                throw new IOException("Archivo invalido");
            }
            
            for (int i = 0;i<cantidad; i++) {
                lista.agregar(new Cancion(archivo.readUTF(), archivo.readUTF(), archivo.readDouble(), archivo.readUTF(), archivo.readUTF(), archivo.readUTF()));
            }
        }
        return lista;
    }
}
