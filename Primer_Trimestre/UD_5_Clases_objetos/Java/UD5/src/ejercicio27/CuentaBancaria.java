
package ejercicio27;

/**
 *
 * @author fran
 */

public class CuentaBancaria {
    
    private String titular;
    private double saldo;
    
    public CuentaBancaria(String titular, double saldo) {
        
        this.titular=titular;
        this.saldo=saldo;
        
    }
    
    public String getTitular() {
        
        return titular;
        
    }
    
    public double getSaldo() {
        
        return saldo;
        
    }
    
    // Es mejor utilizar ingresar y retirar porque asi tiene mas sentido en el contexto y por seguridad
    public void ingresar(double cantidad) {
        
        if(cantidad > 0) saldo+=cantidad;
        
    }
    
    public void retirar(double cantidad) {
        
        if(cantidad > 0 && cantidad <= saldo) saldo-=cantidad;
        
    }
    
    public void mostrarInformacion() {
        
        System.out.println("Titular: " + titular + "\n Saldo: " + saldo);
        
    }
    
}
