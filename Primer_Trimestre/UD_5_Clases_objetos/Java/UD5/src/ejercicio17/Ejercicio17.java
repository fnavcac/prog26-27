
package ejercicio17;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author fran
 */

public class Ejercicio17 {
    
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Introduce tu nombre:");
        
        String nombre = entrada.nextLine();
        
        System.out.println("Introduce un numero maximo:");
        
        int numMaximo = entrada.nextInt();
        
        Random generador = new Random();
        
        int numero = generador.nextInt(numMaximo + 1);
        
        System.out.println("Nombre: " + nombre + "\nNumero aleatorio: " + numero);
        
    }
            
    
}
