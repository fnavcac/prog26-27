
package ejercicio11;

/**
 *
 * @author 03_1DAW
 */

public class Producto {
    
    private String nombre;
    
    private double precio;
    
    private int stock;
    
    private String categoria;
    
    
    public Producto(String nombre, double precio, int stock, String categoria) {
        
        this.nombre=nombre;
        this.precio=precio;
        this.stock=stock;
        this.categoria=categoria;
        
    }
    
    public void mostrarInformacion() {
        
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Stock: " + stock);
        System.out.println("Categoria: " + categoria);
                
        
    }
    
    public double calcularValorStock() {
        
        double valorStock = precio*stock;
        
        return valorStock;
        
    }
    
    public void actualizarStock(int cantidad) {
        
        this.stock=cantidad;
        
    }
    
    public boolean tieneStock() {
        
        if(stock > 0) return true;
        
        else return false;
        
    }
    
    public double aplicarDescuento(double procentaje) {
        
        double precioNuevo = precio * procentaje;
        
        return precioNuevo;
        
    }
    
}
