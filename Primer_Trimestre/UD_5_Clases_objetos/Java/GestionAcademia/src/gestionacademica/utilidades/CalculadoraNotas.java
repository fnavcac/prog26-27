
package gestionacademica.utilidades;

/**
 *
 * @author 03_1DAW
 */

public class CalculadoraNotas {
    
    public static boolean esAprobado(double nota) {
        
        boolean aprobado;
        
        if (nota >= 5.0) aprobado=true;
        
        else aprobado = false;
        
        return aprobado;
        
    }
    
    public static double calcularMedia(double nota1, double nota2) {
        
        double media =  (nota1 + nota2) / 2;
        
        return media;
        
    }
    
}
