
package ejercicio35;

/**
 *
 * @author 03_1DAW
 */

public class Alumno {
    
    private String nombre;
    
    private int edad;
    
    private static int numeroAlumnos = 0; // Se puede o no inicializar
    
    public Alumno(String nombre, int edad) {
        
        this.nombre = nombre;
        
        this.edad = edad;
        
        numeroAlumnos++;
        
    }
    
    public String getNombre() {
        
        return nombre;
        
    }
    
    public static int getNumeroAlumnos() {
        
        return numeroAlumnos;
        
    }
    
}
