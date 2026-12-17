
package modelo;

/**
 *
 * @author 03_1DAW
 */

public enum TipoAnimal {
    
    PERRO(35),
    GATO(30),
    AVE(25),
    EXOTICO(45);
    
    private double tarifaBase;
    
    private TipoAnimal(double tarifaBase) {
        
        this.tarifaBase=tarifaBase;
        
    }
    
    public double getTarifaBase() {
        
        TipoAnimal tipo = this;
        
        switch (tipo) {
            
            case PERRO:
                tarifaBase = 35;
                break;
             
            case GATO:
                tarifaBase = 30;
                break;
            
            case AVE:
                tarifaBase = 25;
                break;
                
            case EXOTICO:
                tarifaBase = 45;
                break;
                
            default:
                //Se asume como exotico el animal
                tarifaBase = 45;
                break;
            
        }
        
        return tarifaBase;
        
    }
    
}
