
package gestionacademica.modelo;

/**
 *
 * @author 03_1DAW
 */

public class Alumno {
    
    private String nombre;
    
    private double nota;
    
    public Alumno(String nombre, double nota) {
        
        this.nombre=nombre;
        this.nota=nota;
        
    }
    
    public String getNombre() {
        
        return nombre;
        
    }
    
    public double getNota() {
        
        return nota;
        
    }
    
    public void mostrarInformacion() {
        
        System.out.println("Nombre: " + nombre + "\nNota: " + nota);
        
    }
    
}
