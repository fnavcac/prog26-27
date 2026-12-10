
package ejercicio35;

/**
 *
 * @author 03_1DAW
 */
public class Main {
    
    public static void main(String[] args) {
        
        Alumno a1 = new Alumno("Fran", 22);
        
        Alumno a2 = new Alumno("Pepe", 33);
        
        Alumno a3 = new Alumno("Juan", 44);
        
        Alumno a4 = new Alumno("Ana", 55);
        
        
        System.out.println("Nombre: " + a1.getNombre());
        
        System.out.println("Nombre: " + a2.getNombre());
        
        System.out.println("Nombre: " + a3.getNombre());
        
        System.out.println("Nombre: " + a4.getNombre());
        
        
        System.out.println("Numero de alumnos: " + Alumno.getNumeroAlumnos());
        
    }
    
}
