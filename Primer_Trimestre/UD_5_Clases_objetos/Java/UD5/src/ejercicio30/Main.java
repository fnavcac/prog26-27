
package ejercicio30;

/**
 *
 * @author 03_1DAW
 */

public class Main {
    
    public static void main(String[] args) {
        
        System.out.println(Calculadora.sumar(3, 4));
        
        System.out.println(Calculadora.restar(3, 4));
        
        System.out.println(Calculadora.multiplicar(3, 4));
        
        
        System.out.println(Calculadora.dividir(3, 0)); // Nos devuelve 0
        
        System.out.println(Calculadora.dividir(3, 4));
        
    }
    
}
