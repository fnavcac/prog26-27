
package ejercicio46;

/**
 *
 * @author 03_1DAW
 */

public enum ColorSemaforo {
    
    ROJO(1), AMARILLO(2), VERDE(3);
    
    private int color;
    
    ColorSemaforo(int color) {
        
        this.color = color;
        
    }
    
    public String mostrarAccion() {
        
        String accion;
        
        switch (this.color) {
            
            case 1:
                accion = "detenerse";
                break;
                
            case 2:
                accion = "precaucion";
                break;
                
            case 3:
                accion = "continuar";
                break;
                
            default:
                accion = "";
            
        }
        
        return accion;
        
    }
    
}
