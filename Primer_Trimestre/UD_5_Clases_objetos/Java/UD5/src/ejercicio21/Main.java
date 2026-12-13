
package ejercicio21;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        Libro l1 = new Libro("Libro 1", "Autor 1");
        
        Libro l2 = new Libro("Libro 2", "Autor 2", 400);
        
        l1.mostrarInformacion();
        
        l2.mostrarInformacion();
        
    }
    
}
