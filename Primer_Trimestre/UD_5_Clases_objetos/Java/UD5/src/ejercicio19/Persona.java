
package ejercicio19;

/**
 *
 * @author 03_1DAW
 */
public class Persona {
    
    String nombre;
    
    int edad;
    
    public Persona() {
        
        
        
    }
    
    public Persona(String nombre, int edad) {
        
        this.nombre = nombre;
        
        if (edad >= 0) {
            
            this.edad = edad;
            
        }
        
    }
    
    void mostrarPersona() {
        
        System.out.println("\nNombre: " + nombre + "\nEdad: " + edad);
        
    }
    
}
