
package ejercicio24;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        ReservaHotel r1 = new ReservaHotel("fran");
        
        ReservaHotel r2 = new ReservaHotel("ana", 3);
        
        ReservaHotel r3 = new ReservaHotel("juan", 5, 150);
        
        
        r1.mostrarReserva();
        
        r2.mostrarReserva();
        
        r3.mostrarReserva();
        
    }
    
}
