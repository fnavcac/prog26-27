
package ejercicio15;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        CuentaBancaria c1 = new CuentaBancaria("fran", 001, 200);
        CuentaBancaria c2 = new CuentaBancaria("ana", 002, 5000);
        
        c1.ingresar(100);
        
        c2.retirar(50);
        
        c1.mostrarSaldo();
        
        c2.mostrarSaldo();
        
        c1.retirar(4000);
        
        c1.mostrarSaldo();
        
    }
    
}
