
package ejercicio3;

/**
 *
 * @author fran
 */


/*
Dos posibles estados de una cuenta bancaria serian los que tienen 2 objetos
con diferentes atributos.
*/
public class CuentaBancaria {
    
    // Atributos
    int numCuenta;
    
    String titular;
    
    double saldo;
    
    String tipoCuenta;
    
    // Metodos
    
    // Modifica el estado del objeto
    void ingresar(double cantidad) {
        
        saldo += cantidad;
        
    }
    
    // Modifica el estado del objeto
    void retirar(double cantidad) {
        
        saldo -= cantidad;
        
    }
    
    void consultarSaldo() {
        
        System.out.println("Tiene un saldo de: " + saldo);
        
    }
    
    void mostrarTitulad() {
        
        System.out.println("El titular de la cuenta es: " + titular);
        
    }
    
}