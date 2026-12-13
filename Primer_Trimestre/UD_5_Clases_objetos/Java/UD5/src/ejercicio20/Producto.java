
package ejercicio20;

/**
 *
 * @author fran
 */

public class Producto {
    
    private String nombre;
    private double precio;
    private int stock;
    
    public Producto(String nombre, double precio, int stock) {
        
        this.nombre=nombre;
        this.precio=precio;
        this.stock=stock;
        
    }
    
    public void mostrarDatos() {
        
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Stock: " + stock);
        
    }
    
}
