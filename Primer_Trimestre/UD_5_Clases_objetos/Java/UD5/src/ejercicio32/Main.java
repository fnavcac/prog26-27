
package ejercicio32;

import java.util.Scanner;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
        int a, b;
        
        System.out.println("Introduce el primer numero (a):");
        
        a = entrada.nextInt();
        
        System.out.println("Introduce el segundo numero (b):");
        
        b = entrada.nextInt();
        
        System.out.println("Es par a? " + UtilidadesMatematicas.esPar(a));
        
        System.out.println("Es par b? " + UtilidadesMatematicas.esPar(b));
        
        System.out.println("Es positivo a? " + UtilidadesMatematicas.esPositivo(a));
        
        System.out.println("Es positivo b? " + UtilidadesMatematicas.esPositivo(b));
        
        System.out.println("Es multiplo a de b? " + UtilidadesMatematicas.esMultiplo(a, b));
        
        System.out.println("Cual es mayor? " + UtilidadesMatematicas.mayor(a, b));
        
    }
    
}
