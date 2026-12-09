
package ejercicio25;

/**
 *
 * @author 03_1DAW
 */

public class Persona {
    
    // Atributos
    private String nombre;
    private int edad;
    
    // Constructores
    public Persona(String nombre, int edad) {
        
        this.nombre = nombre;
        if(edad >= 0) this.edad =  edad;
        
        //this.setEdad(edad);
        
    }
    
    public Persona() {
        
        
        
    }
    
    // Getters y Setters
    public String getNombre() {
        
        return nombre;
        
    }
    
    public int getEdad() {
        
        return edad;
        
    }
    
    public void setNombre(String nombre) {
        
        this.nombre = nombre;
        
    }
    
    public void setEdad(int edad) {
        
        if(edad >= 0) this.edad = edad;
        
        //this.edad = Math.abs(edad);
        
    }
    
    public void mostrarInformacion() {
        
        System.out.println("\nNombre: " + getNombre() + "\nEdad: " + getEdad());
        
    }
    
}
