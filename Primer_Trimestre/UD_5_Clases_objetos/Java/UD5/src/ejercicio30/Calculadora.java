
package ejercicio30;

/**
 *
 * @author 03_1DAW
 */

public class Calculadora {
    
    public static int sumar(int a, int b) {
        
        return a + b;
        
    }
    
    public static int restar(int a, int b) {
        
        return a - b;
        
    }
    
    public static int multiplicar(int a, int b) {
        
        return a * b;
        
    }
    
    public static double dividir(double a, double b) {
        
        if(b == 0) return 0;
        
        return a / b;
        
    }
    
}
