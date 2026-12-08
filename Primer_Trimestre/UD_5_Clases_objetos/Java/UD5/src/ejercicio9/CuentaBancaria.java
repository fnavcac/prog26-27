
package ejercicio9;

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
    void mostrarSaldo() {
        
        System.out.println("Saldo:" + saldo);
        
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
