
package ejercicio22;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        Coche c1 = new Coche();
        
        Coche c2 = new Coche("Seat", "Ibiza");
        
        Coche c3 = new Coche("Seat", "Cordoba");
        
        
        c1.mostrarInformacion();
        
        c2.mostrarInformacion();
        
        c3.mostrarInformacion();
        
    }
    
}
