
package ejercicio37;

/**
 *
 * @author 03_1DAW
 */

public class Coche {
    
    private String marca;
    
    private String modelo;
    
    private static int totalCoches=0;
    
    public Coche() {
        
        
        
    }
    
    public Coche(String marca, String modelo) {
        
        this.marca = marca;
        
        this.modelo = modelo;
        
        totalCoches++;
        
    }
    
    public void mostrarInformacion() {
        
        System.out.println("\nMarca: " + marca + "\nModelo: " + modelo);
        
    }
    
    public static void mostrarTotalCoches() {
        
        System.out.println("\nTotal de coches: " + totalCoches);
        
    }
    
}
