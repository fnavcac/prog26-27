
package ejercicio27;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        CuentaBancaria c1 = new CuentaBancaria("Fran", 100);
        
        c1.mostrarInformacion();
        
        c1.ingresar(-500);
        
        c1.mostrarInformacion();
        
        c1.ingresar(50);
        
        c1.mostrarInformacion();
        
        
        c1.retirar(4000);
        
        c1.mostrarInformacion();
        
        c1.retirar(25);
        
        c1.mostrarInformacion();
        
    }
    
}
