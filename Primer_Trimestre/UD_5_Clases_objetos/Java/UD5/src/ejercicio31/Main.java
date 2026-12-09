
package ejercicio31;

import java.util.Scanner;

/**
 *
 * @author 03_1DAW
 */

public class Main {
    
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Introduce una temperatura en Celsius:");
        
        double temperatura = entrada.nextDouble();
        
        
        System.out.println("Farenheit: " + ConversorTemperaturas.celsiusAFahrenheit(temperatura));
        
        System.out.println("Celsius: " + temperatura);
        
        System.out.println("Farenheit: " + ConversorTemperaturas.celsiusAKelvin(temperatura));
        
    }
    
}
