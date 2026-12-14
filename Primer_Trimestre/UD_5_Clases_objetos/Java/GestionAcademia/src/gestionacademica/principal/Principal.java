
package gestionacademica.principal;

import gestionacademica.modelo.Alumno;
import gestionacademica.utilidades.CalculadoraNotas;

/**
 *
 * @author 03_1DAW
 */

public class Principal {
    
    public static void main(String[] args) {
     
        Alumno a1 = new Alumno("Fran", 5);
    
        Alumno a2 = new Alumno("Ana", 10);
    
        Alumno a3 = new Alumno("Pepe", 0.5);
        
    
        System.out.println("\nEl alumno " + a1.getNombre() + "\nHa aprobado? " + CalculadoraNotas.esAprobado(a1.getNota()));
        
        System.out.println("\nEl alumno " + a2.getNombre() + "\nHa aprobado? " + CalculadoraNotas.esAprobado(a2.getNota()));
        
        System.out.println("\nEl alumno " + a3.getNombre() + "\nHa aprobado? " + CalculadoraNotas.esAprobado(a3.getNota()));
        
        
        System.out.println("\nNota media: " + CalculadoraNotas.calcularMedia(a1.getNota(), a3.getNota()));
        
    }
    
}
