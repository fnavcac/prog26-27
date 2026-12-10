
package ejercicio38;

import java.util.Scanner;

/**
 *
 * @author 03_1DAW
 */

public class Main {
    
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Introduce el precio de un producto:");
        
        double precio = entrada.nextDouble();
        
        System.out.println("Precio con IVA: " + (precio+(precio*Configuracion.IVA)));
        
        System.out.println("Precio con DESCUENTO: " + (precio+(precio*Configuracion.DESCUENTO)));
        
        System.out.println("Precio con IVA: " + (precio+(precio*Configuracion.IVA)));
        
    }
    
}
