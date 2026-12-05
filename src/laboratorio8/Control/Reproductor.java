/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio8.Control;

import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import laboratorio8.Modelo.*;
/**
 *
 * @author Abril
 */
public class Reproductor {
    private Clip clip;
    private Cancion actual;
    
    public static double duracion(File archivo) throws Exception {
        try (AudioInputStream audio = AudioSystem.getAudioInputStream(archivo)) {
            return audio.getFrameLength() / (double) audio.getFormat().getFrameRate();
            
        }
    }
    public void seleccionar(Cancion c) throws Exception {
        liberar();
        Clip nuevo = AudioSystem.getClip();
        try (AudioInputStream audio = AudioSystem.getAudioInputStream(new File(c.getRuta()))) {
            nuevo.open(audio);
            
        } catch (Exception e) {
            nuevo.close();
            throw e;
        }
        clip = nuevo;
        actual = c;
        
    }
    public void play() {
        if (clip != null) {
            if (clip.getFramePosition() >= clip.getFrameLength()) clip.setFramePosition(0);
            clip.start();
        }
    }
    public void pause(){ 
        if (clip != null) clip.stop();
        
    }
    
    public void stop(){ 
        if (clip != null){ 
            clip.stop(); clip.setFramePosition(0); 
        } 
    }
    
    public void liberar(){
        if (clip != null){ 
            clip.stop();
            clip.close();
        } 
        clip = null;
        actual = null;
    }
    
    public Cancion getActual(){
        return actual; 
    }
    
    public boolean estaReproduciendo() {
        return clip != null && clip.isRunning();
    }
    
    public double progreso(){
        return clip == null ? 0 : clip.getMicrosecondPosition() / 1000000.0; 
    }
    
    // Envia una fraccion del length, este es un fix para que mi JProgressBar se actualize correctamente
    public double fraccion() {
    if (clip == null || clip.getFrameLength() <= 0) return 0;
    
    return clip.getFramePosition() / (double) clip.getFrameLength();
}
}
