
package ejercicio14;

/**
 *
 * @author 03_1DAW
 */

public class Main {
    public static void main(String[] args) {
        
        Producto producto1 = new Producto();
        
        Producto producto2 = new Producto();
        
        Producto producto3 = new Producto();
        
        
        producto1.nombre = "Lapiz";
        
        producto1.precio = 20.1;
        
        producto1.stock = 5;
        
        producto2.nombre = "Boli";
        
        producto2.precio = 5.1;
        
        producto2.stock = 10;
        
        producto3.nombre = "Goma de borrar";
        
        producto3.precio = 13;
        
        producto3.stock = 2;
        
        
        producto1.mostrarInformacion();
        
        producto2.mostrarInformacion();
        
        producto3.mostrarInformacion();
        
        
        producto2.stock += 5;
        
        producto2.mostrarInformacion();
        
    }
}
