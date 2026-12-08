
package ejercicio26;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        Producto p1 = new Producto("lapiz", 2.5, 5);
        
        Producto p2 = new Producto("goma", 4.2, 28);
        
        Producto p3 = new Producto("boli", 3.0, 2);
        
        
        p1.setPrecio(4);
        
        p1.setStock(50);
        
        p2.setPrecio(-999);
        
        System.out.println("P1: " + p1.calcularValorStock());
        
        System.out.println("P2: " + p2.calcularValorStock());
        
        System.out.println("P3: " + p3.calcularValorStock());
        
    }
    
}
