
package ejemplos;

/**
 *
 * @author 03_1DAW
 */

public class CuentaBancaria {
    
    String titular;
    double saldo;
    
    public CuentaBancaria() {
        
        
        
    }
    
    public CuentaBancaria(String titular, double saldo) {
        
        this.titular = titular;
        
        if (saldo >= 0) {
            
            this.saldo = saldo;
            
        } else {
            
            this.saldo = 0;
            
        }

    }
    
    void ingresar(double cantidad) {
        
        saldo += cantidad;
        
    }
    
    void mostrarSaldo() {
        
        System.out.println(titular + ": " + saldo + " euros");
        
    }
    
}
