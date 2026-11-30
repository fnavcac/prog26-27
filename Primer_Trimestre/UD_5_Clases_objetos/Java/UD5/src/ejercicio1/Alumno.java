
package ejercicio1;

/**
 *
 * @author 03_1DAW
 */

public class Alumno {

    // Atributos
    String nombre;
    
    int edad;
    
    int curso;
    
    String expediente;
    
    // Metodos
    void estudiar() {
        
        System.out.println("El alumno estudia");
        
    }
    
    void matricularse() {
        
        expediente = "9999999999999999";
        
    }
    
    void mostrarDatos() {
        
        System.out.println("Nombre: " + nombre);
        
        System.out.println("Edad: " + edad);
        
        System.out.println("Curso: " + curso);
        
        System.out.println("Nº expediente: " + expediente);
        
    }
}
