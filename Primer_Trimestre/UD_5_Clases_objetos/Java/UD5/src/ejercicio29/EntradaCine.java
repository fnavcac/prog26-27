
package ejercicio29;

/**
 *
 * @author fran
 */

public class EntradaCine {
    
    private String pelicula;
    private int fila;
    private int asiento;
    private double precio;
    private boolean vendida;
    
    public EntradaCine() {
        
    }
    
    public EntradaCine(String pelicula, int fila, int asiento, double precio, boolean vendida) {
        
        setPelicula(pelicula);
        setFila(fila);
        setAsiento(asiento);
        setPrecio(precio);
        vender();
        
    }

    public String getPelicula() {
        return pelicula;
    }

    public int getFila() {
        return fila;
    }

    public int getAsiento() {
        return asiento;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean getVendida() {
        return vendida;
    }
    
    public void vender() {
        
        if(vendida) {
            
            System.out.println("La entrada ya esta vendida.");
            
        } else {
            
            vendida = true;
            
            System.out.println("Venta realizada");
            
        }
        
        
    }
    
    public void cancelarVenta() {
        
        if(!vendida) {
            
            System.out.println("La entrada no esta vendida");
            
        } else {
            
            vendida = false;
          
            System.out.println("Cancelacion realizada");
            
        }
        
        
    }
    
    
    public void setPelicula(String pelicula) {
        if(!pelicula.isEmpty()) this.pelicula = pelicula;
    }

    public void setFila(int fila) {
        if(fila>0) this.fila = fila;
    }

    public void setAsiento(int asiento) {
        if(asiento>0) this.asiento = asiento;
    }

    public void setPrecio(double precio) {
        if(precio>=0) this.precio = precio;
    }
    
    
    public void mostrarEntrada() {
        
        System.out.println("\nPelicula: " + getPelicula());
        System.out.println("Fila: " + getFila());
        System.out.println("Asiento: " + getAsiento());
        System.out.println("Precio: " + getPrecio());
        
    }

    
}
