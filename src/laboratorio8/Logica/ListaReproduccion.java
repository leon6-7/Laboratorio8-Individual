/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio8.Logica;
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
    padre= new File("/laboratorio8","ListaRep"); 
    padre.mkdir();
    
    rlist= new RandomAccessFile("laboratorio8/listaRep/codigos.emp", "rw");
    slist = new RandomAccessFile("laboratorio8/listaRep/lista.Rep","rw");
    
    }

    private void initCodes() throws IOException{ 
        if(rlist.length()==0){
            rlist.writeInt(1);
        }
    }
    
    private int getCode() throws IOException{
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
    public void BuscarCancion(int codigo){
        
    
    }
    
    public void agregarCancion(String nombreCancion, String artista,float duracion, String ImgDir, String genre) throws IOException{
        int code = getCode();
        slist.seek(slist.length());
        slist.writeInt(code);
        slist.writeUTF(nombreCancion);
        slist.writeUTF(artista);
        slist.writeFloat(duracion);
        slist.writeUTF(ImgDir);
        slist.writeUTF(genre);
        
    }
    
}

