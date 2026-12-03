
package ejemplos;

/**
 *
 * @author 03_1DAW
 */

public class Main {
    
    public static void main(String[] args) {
        
        
        CuentaBancaria c0 = new CuentaBancaria();
        
        CuentaBancaria c1 = new CuentaBancaria("Fran", -23);
        
        CuentaBancaria c2 = new CuentaBancaria("Joselu", 100);
        
        
        c2.ingresar(100);
        
        c0.mostrarSaldo();
        
        c1.mostrarSaldo();
        
        c2.mostrarSaldo();
        
    }
    
}
