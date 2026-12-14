
package ejercicio45;

/**
 *
 * @author 03_1DAW
 */

public class Main {
    
    public static void main(String[] args) {
        
        DiaSemana dia = DiaSemana.SABADO;
        
        System.out.println("Dia seleccionado: " + dia);
        
        
        switch (dia) {
            
            case SABADO, DOMINGO:
                System.out.println("\nFin de semana");
                break;
                
            case LUNES, MARTES, MIERCOLES, JUEVES, VIERNES:
                System.out.println("\nLaborable");
                break;
            
            default:
                System.out.println("\nNo se ha seleccionado un dia valido");
                break;
            
        } 
        
    }
    
}