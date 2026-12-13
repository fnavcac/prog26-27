
package ejercicio28;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        Alumno a1 = new Alumno();
        
        Alumno a2 = new Alumno("fran", 6, 20);
        
        Alumno a3 = new Alumno("ana", -5, 24);
        
        Alumno a4 = new Alumno("juan", 9, 18);
        
        Alumno a5 = new Alumno("manolo", -6, -20);
        
        
        a1.mostrarInformacion();
        a2.mostrarInformacion();
        a3.mostrarInformacion();
        a4.mostrarInformacion();
        a5.mostrarInformacion();
        
    }
    
}
