
package ejercicio50;

/**
 *
 * @author fran
 */



/*

Producto
--------------------------------
- nombre: String
- precio: double
- stock: int
--------------------------------
+ Producto(nombre: String, precio: double, stock: int)
+ getNombre(): String
+ getPrecio(): double
+ vender(cantidad: int): boolean
+ reponer(cantidad: int): void

*/

// La clase se llama Producto
public class Producto {
    
    // Tiene 3 atributos privados (-)
    private String nombre;
    private double precio;
    private int stock;
    
    /*
    En Java conviene implementarse casi todos los atributos como privados
    por seguridad (Encapsulamiento), algunos que no se deben poner como
    privados son los static y los final.
    */
    
    // Aparecen 5 metodos publicos (+)
    // Producto(String nombre, double precio, int stock) es el constructor
    public Producto(String nombre, double precio, int stock) {
        
        this.nombre=nombre;
        this.precio=precio;
        this.stock=stock;
        
    }
    
    public String getNombre() {
        
        return nombre;
        
    }
    
    public double getPrecio() {
        
        return precio;
        
    }
    
    // vender(int cantidad) devuelve un boolean
    public boolean vender(int cantidad) {
        
        if (cantidad < stock) {
            
            stock -= cantidad;
            
            return true;
        
        }
        
        return false;
        
    }
    
    // reponer(int cantidad) recibe un entero
    public void reponer(int cantidad) {
        
        stock += cantidad;
        
    }
    
}
