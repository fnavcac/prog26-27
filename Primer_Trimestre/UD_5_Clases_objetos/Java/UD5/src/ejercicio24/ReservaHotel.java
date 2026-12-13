
package ejercicio24;

/**
 *
 * @author fran
 */

public class ReservaHotel {
    
    private String nombreCliente;
    private int numeroNoches;
    private double precioNoche;
    
    public ReservaHotel(String nombreCliente) {
        
        this.nombreCliente=nombreCliente;
        this.numeroNoches=1;
        this.precioNoche=50;
        
    }
    
    public ReservaHotel(String nombreCliente, int numeroNoches) {
        
        this.nombreCliente=nombreCliente;
        
        if(numeroNoches > 0) this.numeroNoches=numeroNoches;
        else this.numeroNoches = 1;
        
        this.precioNoche = 50;
        
    }
    
    public ReservaHotel(String nombreCliente, int numeroNoches, double precioNoche) {
        
        this.nombreCliente=nombreCliente;
        
        if(numeroNoches > 0) this.numeroNoches=numeroNoches;
        else this.numeroNoches = 1;
        
        if(precioNoche > 0) this.precioNoche=precioNoche;
        else this.precioNoche = 50;
        
    }
    
    public double calcularTotal() {
        
        double importeTotal = numeroNoches * precioNoche;
        
        return importeTotal;
        
    }
    
    public void mostrarReserva() {
        
        System.out.println("\nNombre cliente: " + nombreCliente + "\n Noches reservadas: " + numeroNoches + "\n Importe total: " + this.calcularTotal());
        
    }
    
}
