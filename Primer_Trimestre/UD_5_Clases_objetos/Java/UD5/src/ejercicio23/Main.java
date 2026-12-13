
package ejercicio23;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        CuentaBancaria c1 = new CuentaBancaria("fran", 200);
        
        CuentaBancaria c2 = new CuentaBancaria("", 300);
        
        CuentaBancaria c3 = new CuentaBancaria("ana", -2000);
        
        CuentaBancaria c4 = new CuentaBancaria("", -200);
        
        
        c1.mostrarCuenta();
        c2.mostrarCuenta();
        c3.mostrarCuenta();
        c4.mostrarCuenta();
        
    }
    
}
