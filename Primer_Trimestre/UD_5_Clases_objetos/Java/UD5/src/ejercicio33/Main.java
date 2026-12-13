
package ejercicio33;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        Rectangulo r1 = new Rectangulo(3, 5);
        
        Rectangulo r2 = new Rectangulo(10, 5);
        
        System.out.println("\nArea: " + r1.calcularArea());
        
        System.out.println("Perimetro: " + r1.calcularPerimetro());
        
        
        System.out.println("\nArea: " + r2.calcularArea());
        
        System.out.println("Perimetro: " + r2.calcularPerimetro());
        
        
        System.out.println("\nArea otro rectangulo: " + Rectangulo.calcularArea(8, 10));
        
        // Porque uno pertenece a la clase y el otro a la instancia de clase
    }
    
}
