
package ejercicio41;

import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;

/**
 *
 * @author 03_1DAW
 */

public class Main {
    
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
        ArrayList<Integer> listaNumeros = new ArrayList();
        
        for (int i=0; i<5; i++) {
            
            System.out.println("Introduce un numero:");
            
            listaNumeros.add(entrada.nextInt());
            
        }
        
        System.out.println("\nLista de numeros:");
        
        for (int numero: listaNumeros) {
            
            System.out.print(numero + " ");
            
        }
        
        System.out.println("\n\nGenerar un numero aleatorio entre 1 y 10");
        
        Random aleatorio = new Random();
        
        int numAleatorio = aleatorio.nextInt(10) + 1;
        
        System.out.println("\nNumero aleatorio: " + numAleatorio);
        
        
        if(listaNumeros.contains(numAleatorio)) System.out.println("\nEl numero esta en la lista");
        else System.out.println("\nEl numero no esta en la lista");
        
    }
    
}
