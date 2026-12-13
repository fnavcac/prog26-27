
package ejercicio22;

/**
 *
 * @author fran
 */

public class Coche {
    
    private String marca;
    private String modelo;
    private int velocidad;
    
    public Coche() {
        
        this.marca = "Desconocida";
        this.modelo = "Sin modelo";
        this.velocidad = 0;
        
    }
    
    public Coche(String marca, String modelo) {
        
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = 0;
        
    }

    
    public String getMarca() {
        return marca;
    }
   
    public void setMarca(String marca) {
        this.marca = marca;
    }
   
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }
    
    public void mostrarInformacion() {
        
        System.out.println("\nMarca: " + getMarca() + " \nModelo: " + getModelo() + " \nVelocidad: " + getVelocidad());
        
    }
    
}
