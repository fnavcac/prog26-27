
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
    
    double descuentoAplicado = 0.1;
    
    // Metodos
    double calcularPrecioSinDescuento() {
        
        //if(numeroNoches > 7) 
        
        double precio = numeroNoches * precioNoche;
        
        return precio;
        
    }
    
    double calcularPrecioFinal() {
        
        double precioFinal;
        
        if(esEstanciaLarga()) {
            
            precioFinal = calcularPrecioSinDescuento() * (100 - descuentoAplicado);
            
        } else {
            
            precioFinal = calcularPrecioSinDescuento();
            
        }
        
        return precioFinal;
        
    }
    
    boolean esEstanciaLarga() {
        
        if (numeroNoches > 7) return true;
        
        else return false;
        
    }
    
    void mostrarFactura() {
        
        System.out.println("==========================");
        System.out.println("Factura");
        System.out.println("==========================");
        System.out.println("Nombre: " + nombreCliente);
        System.out.println("Numero de noches: " + numeroNoches);
        System.out.println("Precio por noche: " + precioNoche);
        System.out.println("Precio final: " + calcularPrecioFinal());
                
        
    }
    
}
