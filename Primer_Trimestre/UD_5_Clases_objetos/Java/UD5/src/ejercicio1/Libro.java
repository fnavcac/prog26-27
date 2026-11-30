
package ejercicio1;

/**
 *
 * @author 03_1DAW
 */

public class Libro {

    // Atributos
    String titulo;
    
    String autor;
    
    String isbn;
    
    boolean disponible;
    
    // Metodo
    void prestar() {
        
        System.out.println("Se presta el libro");
        
    }
    
    void devolver() {
        
        System.out.println("Se devuelve el libro");
        
    }
    
    void mostrarDatos() {
        
        System.out.println("Titulo" + titulo);
        System.out.println("Autor" + autor);
        System.out.println("ISBN" + isbn);
        System.out.println("Diponible" + disponible);
        
    }
    
}
