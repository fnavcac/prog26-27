
package ejercicio51;

/**
 *
 * @author fran
 */

// Si es de paquete (~)

public class CuentaBancaria {
    
    // Atributos privados (-)
    private String titular;
    private double saldo;

    // 5 Metodos publicos (+)
    
    // Constructor
    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }
    
    // Devuelve String
    public String getTitular() {
        return titular;
    }

    // Devuelve double
    public double getSaldo() {
        return saldo;
    }

    // Devuelve void, nada
    public void ingresar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
        }
    }

    // Devuelve boolean
    public boolean retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            return true;
        }
        return false;
    }

}
