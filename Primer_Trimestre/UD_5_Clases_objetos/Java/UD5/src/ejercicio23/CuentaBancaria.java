
package ejercicio23;

/**
 *
 * @author fran
 */

public class CuentaBancaria {
    
    private String titular;
    private double saldo;
    
    public CuentaBancaria(String titular, double saldo) {
        
        if (titular.isEmpty()) { // Tambien se puede usar el .isBlank()
            
            this.titular = "Titular desconocido";
            
        } else {
            
            this.titular=titular;
            
        }
        
        if (saldo > 0) {
            
            this.saldo=saldo;
            
        } else {
            
            this.saldo=0;
            
        }
        
    }
    
    public void mostrarCuenta() {
        
        System.out.println("\nTitular: " + getTitular() + " \nSaldo: " + getSaldo());
        
    }
    
    public String getTitular() {
        return titular;
    }
    
    public void setTitular(String titular) {
        this.titular = titular;
    }
    
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
}
