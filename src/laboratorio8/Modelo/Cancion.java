/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio8.Modelo;

/**
 *
 * @author Abril
 */
public class Cancion {
    private final String nombre, artista, genero, ruta, imagen;
    private final double duracion;

    public Cancion(String nombre, String artista, double duracion, String imagen, String genero, String ruta) {
        this.nombre = nombre;
        this.artista = artista;
        this.duracion = duracion;
        this.imagen = imagen;
        this.genero = genero;
        this.ruta = ruta;
    }
    public String getNombre(){ 
        return nombre;
    }
    public String getArtista(){
        return artista;
    }
    public double getDuracion(){
        return duracion;
    }
    public String getImagen(){
        return imagen;
    }
    public String getGenero(){
        return genero;
    }
    public String getRuta(){
        return ruta; 
    }
    
    @Override
    public String toString() {
    int t = (int) duracion;
    return nombre + " | " + artista + " | " + String.format("%d:%02d", t / 60, t % 60);
}
}
