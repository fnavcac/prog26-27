
package ejercicio46;

import java.util.Scanner;

/**
 *
 * @author 03_1DAW
 */

public class Main {
    
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Introduce un numero que indica el color del semaforo:");
        
        int colorSemaforo = entrada.nextInt();
        
        ColorSemaforo s1;
        
        switch (colorSemaforo) {
            
            case 1:
                s1 = ColorSemaforo.ROJO;
                break;
                
            case 2:
                s1 = ColorSemaforo.AMARILLO;
                break;
                
            case 3:
                s1 = ColorSemaforo.VERDE;
                break;
                
            default:
                s1 = ColorSemaforo.ROJO;
                
            
        }
        
        System.out.println("Accion: " + s1);
        
        System.out.println(s1.mostrarAccion());
        
    }
    
}
