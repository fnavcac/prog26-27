
package ejercicio39;

/**
 *
 * @author fran
 */

public class Usuario {
    
    private String nombre;
    private int id;
    private static int contadorUsuarios = 0;
    
    public Usuario(String nombre) {
        
        this.nombre = nombre;
        contadorUsuarios++;
        this.id = contadorUsuarios;
        
    }
    
    public void mostrarInformacion() {
        
        System.out.println("\nNombre: " + nombre + "\nId: " + id);
               
    }
    
    public static int getTotalUsuarios() {
            
        return contadorUsuarios;
            
    }
    
    // Esto podria provocar que dos Usuarios tuvieran el mismo id que se supone que es unico
    public static void reiniciarContador() {
        
        contadorUsuarios = 0;
        
    }
    
}
