
package ejercicio1;

/**
 *
 * @author 03_1DAW
 */

public class Profesor {

    // Atributos
    String nombre;
    
    String especialidad;
    
    String departamento;
    
    String email;
    
    
    // Metodo
    void impartirClase() {
        
        System.out.println("El profesor imparte clase");
        
    }
    
    void corregir() {
        
        System.out.println("Corrige");
        
    }
    
    void mostrarDatos() {
        
        System.out.println("Nombre: " + nombre);
        
        System.out.println("Especialidad: " + especialidad);
        
        System.out.println("Departamento: " + departamento);
        
        System.out.println("Email: " + email);
        
    }
}
