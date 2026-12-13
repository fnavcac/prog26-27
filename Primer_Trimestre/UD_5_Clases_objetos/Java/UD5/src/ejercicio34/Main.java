
package ejercicio34;

import java.util.Scanner;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("\nIntroduce un numero:");
        
        
        int numeroIntroducido = entrada.nextInt();
        
        System.out.println("\nNumero introducido: " + numeroIntroducido);
        
        System.out.println("Es primo? " + UtilidadesNumericas.esPrimo(numeroIntroducido));
                
        System.out.println("Factorial: " + UtilidadesNumericas.factorial(numeroIntroducido));
        
        
        System.out.println("\nIntroduce una base y un exponente:");
        
        int base = entrada.nextInt();
        
        int exponente = entrada.nextInt();
        
        System.out.println("\nPotencia: " + UtilidadesNumericas.potencia(base, exponente));
        
        
        System.out.println("\nIntroduce un valor minimo y maximo para calcular los aleatorios:");
        
        int minimo = entrada.nextInt();
        
        int maximo = entrada.nextInt();
        
        System.out.println("\nNumeros aleatorios:");
        
        System.out.println(UtilidadesNumericas.generarAleatorio(minimo, maximo));
        System.out.println(UtilidadesNumericas.generarAleatorio(minimo, maximo));
        System.out.println(UtilidadesNumericas.generarAleatorio(minimo, maximo));
        System.out.println(UtilidadesNumericas.generarAleatorio(minimo, maximo));
        System.out.println(UtilidadesNumericas.generarAleatorio(minimo, maximo));
        
    }
    
}
