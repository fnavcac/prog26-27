
package principal;

// Hay que importar el paquete añadido con el jar BibliotecaMatematica.jar (Se ha creado el proyecto como Java class library)
// Para crearlo click derecho clean and build y se encuentra en dist
// Para importarlo click derecho en Libraries y Add JAR/Folder...
import matematicas.Conversiones;
import matematicas.Operaciones;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        double conversion = Conversiones.celsiusAFahrenheit(30);
        
        System.out.println(conversion);
        
        double factorial = Operaciones.factorial(4);
        
        System.out.println(factorial);
        
    }
    
    
}
