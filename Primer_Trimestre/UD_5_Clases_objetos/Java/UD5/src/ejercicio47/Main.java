
package ejercicio47;

import java.util.Scanner;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        System.out.println("Tallas disponibles:");
        
        // Para mostrar los valores del enum y su posicion
        for (Talla t1: Talla.values()) {
            
            System.out.println(t1 + ", posicion " + t1.ordinal());
            
        }
        
        System.out.println("\nIntroduce una talla:");
        
        Scanner entrada = new Scanner(System.in);
        
        String valorTalla = entrada.nextLine();
        
        String valorTallaNormalizado = valorTalla.strip().toUpperCase();
        
        // Usando un boolean
        boolean existeEnum = false;
        
        for (Talla t1: Talla.values()) {
            
            // Hay que pasar el valor de enum a String con .toString()
            if (t1.toString().equals(valorTallaNormalizado)) {
                
                existeEnum = true;
                
            }
            
        }
        
        
        if (existeEnum) {
            
            // Para cambiar de String a valor de Talla
            System.out.println("Talla elegida: " + Talla.valueOf(valorTallaNormalizado));
            
        } else {
            
            System.out.println("Talla elegida no valida");
            
        }
        
        
        /*
        
        // Usando captura de excepciones
        try {
            
            // Para cambiar de String a valor de Talla
            System.out.println("Talla elegida: " + Talla.valueOf(valorTallaNormalizado));
            
            
        } catch (IllegalArgumentException e) {
            
            System.out.println("Talla elegida no valida");
            
        }
        */
        
        
    }
    
}
