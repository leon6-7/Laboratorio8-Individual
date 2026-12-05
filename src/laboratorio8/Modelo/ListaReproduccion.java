/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio8.Modelo;
import java.util.ArrayList;

/**
 *
 * @author Abril
 */
public class ListaReproduccion {
    private final ArrayList<Cancion> canciones = new ArrayList<>();
    
    public void agregar(Cancion c){
        canciones.add(c);
    }
    
    public Cancion seleccionar(int i){
        return canciones.get(i); 
    }
    
    public void eliminar(int i){ 
        canciones.remove(i);
    }
    
    public int getCantidad(){
        return canciones.size();
    }
}