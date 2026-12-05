/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio8.persistencia;
import java.io.RandomAccessFile;
import java.io.File;
import java.io.IOException;
/**
 *
 * @author Abril
 */
public class ListaReproduccion {
    RandomAccessFile slist, rlist;
    File padre;
    int codigos;
    public ListaReproduccion()throws IOException{
        try{
            padre= new File("/laboratorio8","ListaRep"); 
            padre.mkdir();

            rlist= new RandomAccessFile("laboratorio8/listaRep/codigos.emp", "rw");
            slist = new RandomAccessFile("laboratorio8/listaRep/lista.Rep","rw");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }

    private void initFila() throws IOException{ 
        if(rlist.length()==0){
            rlist.writeInt(1);
        }
    }
    
    private int getLugar() throws IOException{
        rlist.seek(0);
        int code = rlist.readInt();
        rlist.seek(0);
        rlist.writeInt(code+1);
        return code;
    }
    //FORMATO
    /*
    Nombre
    artista
    duracion
    imgDir
    genero
    */
    public boolean BuscarCancion(String nombreCancion)throws IOException{
        slist.seek(0);
        while(slist.getFilePointer()<slist.length()){
            long pos = slist.getFilePointer();
            
            String nombre = slist.readUTF();
            String artista = slist.readUTF();
            float duracion = slist.readFloat();
            String ImgDir = slist.readUTF();
            String gen = slist.readUTF();
            
            if(nombreCancion.toLowerCase().equals(nombre.toLowerCase())){
            slist.seek(pos);
            return true;
            }
            
            
        }
        return false;
    }
    
    public void agregarCancion(String nombreCancion, String artista,float duracion, String ImgDir, String genre) throws IOException{
        slist.seek(slist.length());
        slist.writeUTF(nombreCancion);
        slist.writeUTF(artista);
        slist.writeFloat(duracion);
        slist.writeUTF(ImgDir);
        slist.writeUTF(genre);
    }
    
}

