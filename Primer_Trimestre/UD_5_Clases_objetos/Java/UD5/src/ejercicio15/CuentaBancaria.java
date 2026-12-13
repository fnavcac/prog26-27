
package ejercicio15;

/**
 *
 * @author fran
 */
public class CuentaBancaria {
    // Atributos
    String titular;
    int numeroCuenta;
    double saldo;
    
    // Metodos
    
    public CuentaBancaria(String titular, int numeroCuenta, double saldo) {
        
        this.titular=titular;
        this.numeroCuenta=numeroCuenta;
        this.saldo=saldo;
        
    }
    
    void mostrarSaldo() {
        
        System.out.println("\nSaldo:" + saldo);
        
    }
    
    void ingresar(double cantidad) {
        
        if (cantidad >= 0) saldo += cantidad;
        
    }
    
    void retirar(double cantidad) {
        
        if (cantidad <= saldo) saldo -= cantidad;
        
    }
    
    void tieneSaldo(double cantidad) {
        
        System.out.println("Saldo: " + saldo);
        
        if (cantidad <= saldo && cantidad >=0) {
            
            System.out.println("Se puede ingresar y retirar");
            
        } else if (cantidad <= saldo) {
            
            System.out.println("Se puede retirar");
            
        } else if (cantidad >=0) {
            
            System.out.println("Se puede ingresar");
            
        } else {
            
            System.out.println("No se puede realizar ninguna operacion");
            
        }
        
    }
}
