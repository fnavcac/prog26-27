
package ejercicio37;

/**
 *
 * @author 03_1DAW
 */

public class Main {
    
    public static void main(String[] args) {
        
        Coche c1 = new Coche("Seat", "Ibiza");
        
        Coche c2 = new Coche("Seat", "Panda");
        
        Coche c3 = new Coche("Seat", "Cordoba");
        
        Coche c4 = new Coche("Volkswagen", "Golf");
        
        Coche c5 = new Coche("Volkswage", "Polo");
        
        
        c1.mostrarInformacion();
        
        c2.mostrarInformacion();
        
        c3.mostrarInformacion();
        
        c4.mostrarInformacion();
        
        c5.mostrarInformacion();
        
        
        Coche.mostrarTotalCoches();
        
    }
    
}
