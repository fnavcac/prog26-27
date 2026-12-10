
package ejercicio36;

/**
 *
 * @author 03_1DAW
 */

public class PaginaWeb {
    
    private String titulo;
    
    // Porque pertenece a la clase y no a la instancia.
    private static int visitas = 0;
    
    public PaginaWeb(String titulo) {
        
        this.titulo=titulo;
        
    }
    
    public void visitar() {
        
        visitas++;
        
    }
    
    public static int getVisitas() {
        
        return visitas;
        
    }
    
}
