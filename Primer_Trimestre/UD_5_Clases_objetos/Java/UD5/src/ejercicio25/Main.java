
package ejercicio25;

/**
 *
 * @author 03_1DAW
 */
public class Main {
    
    public static void main(String[] args) {
        
        Persona p1 = new Persona("Juan", 27);
        
        Persona p2 = new Persona("Pepe", 22);
        
        
        p1.mostrarInformacion();
        
        p2.mostrarInformacion();
        
        
        p1.setEdad(40);
        
        p1.setEdad(-199);
        
        p1.mostrarInformacion();
        
    }
    
}
