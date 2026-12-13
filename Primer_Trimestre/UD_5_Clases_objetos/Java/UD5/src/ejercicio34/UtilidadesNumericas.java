
package ejercicio34;

/**
 *
 * @author fran
 */

public class UtilidadesNumericas {
    
    public static int factorial(int numero) {
        
        if (numero > 0) {
            
            // Variables
            int factorial = 1;

            for (int i=1; i <= numero; i++) {

                factorial *= i;

            }

            return factorial;
            
        } else {
            
            System.out.println("No se puede calcular el factorial de un numero negativo o 0");
            
            return 0;
            
        }
        
        
    }
    
    
    public static boolean esPrimo(int numero) {
        
        if (numero > 0) {
        
            // Variables
            boolean esPrimo = true;

            for (int i = 1; i <= numero; i++) {

                    // Condicion que me dice que no es primo (Distinto de 1 y de si mismo, y divisible entre otro numero)
                    // Numero negativo se considera no primo
                    if ((i != 1 && i != numero && numero % i == 0) | numero < 0) {

                        esPrimo = false;

                    }

            }

            return esPrimo;
        
        } else {
            
            return false;
            
        }
        
    }
    
    public static double potencia(int base, int exponente) {
        
        if(exponente >= 0) {
            
            double potencia = 1;
            
            if(exponente==0) return potencia;
            
            for(int i = 1; i<=exponente; i++) {
                
                potencia *= base;
                
            }
            
            return potencia;
            
        } else {
            
            System.out.println("Un exponente no puede ser negativo");
            
            return 0;
            
        }
        
    }
    
    public static double generarAleatorio (int minimo, int maximo) {
        
        if(minimo <= maximo) {
        
            //Variables
            double numAleatorio;

            numAleatorio = (Math.random() * (maximo - minimo)) + minimo;

            return numAleatorio;
        
        } else {
            
            System.out.println("El valor minimo no puede superar al maximo");
            
            return 0;
            
        }
        
    }
    
    
}
