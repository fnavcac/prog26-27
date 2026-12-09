
package ejercicio32;

/**
 *
 * @author 03_1DAW
 */

public class UtilidadesMatematicas {
    
    public static boolean esPar(int numero) {
        
        boolean par = false;
        
        if(numero % 2 == 0) par=true;
        
        return par;
        
    }
    
    public static boolean esPositivo(int numero) {
        
        boolean positivo = false;
        
        if(numero >= 0) positivo=true;
        
        return positivo;
        
    }
    
    public static boolean esMultiplo(int numero, int divisor) {
        
        boolean multiplo = false;
        
        if(numero % divisor == 0) multiplo = true;
        
        return multiplo;
        
    }
    
    public static int mayor(int a, int b) {
        
        int mayor = a;
        
        if(b > a) mayor = b;
        
        return mayor;
        
    }
    
}
