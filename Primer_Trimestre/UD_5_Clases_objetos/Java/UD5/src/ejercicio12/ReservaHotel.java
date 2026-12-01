
package ejercicio12;

/**
 *
 * @author 03_1DAW
 */

public class ReservaHotel {
    
    // Atributos
    String nombreCliente;
    
    int numeroNoches;
    
    double precioNoche;
    
    double descuentoAplicado;
    
    // Metodos
    double calcularPrecioSinDescuento() {
        
        //if(numeroNoches > 7) 
        
        double precio = numeroNoches * precioNoche;
        
        return precio;
        
    }
    
}
