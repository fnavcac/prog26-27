
package ejercicio26;

/**
 *
 * @author fran
 */

public class Producto {
    
    private String nombre;
    private double precio;
    private int stock;
    
    public Producto(String nombre, double precio, int stock) {
        
        this.nombre = nombre;
        if (precio >= 0) this.precio = precio;
        if (stock >= 0) this.stock = stock;
        
    }
    
    public String getNombre() {
        
        return nombre;
        
    }
    
    public double getPrecio() {
        
        return precio;
        
    }
    
    public int getStock() {
        
        return stock;
        
    }
    
    public void setNombre(String nombre) {
        
        this.nombre = nombre;
        
    }
    
    public void setPrecio(double precio) {
        
        if (precio >= 0) this.precio=precio;
        
    }
    
    public void setStock(int stock) {
        
        if (stock >= 0) this.stock=stock;
        
    }
    
    public double calcularValorStock() {
        
        double valorStock = precio*stock;
        
        return valorStock;
        
    }
    
}
