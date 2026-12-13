
package ejercicio21;

/**
 *
 * @author fran
 */

public class Libro {
    
    private String titulo;
    private String autor;
    private int numeroPaginas=100;
    
    public Libro(String titulo, String autor) {
        
        this.titulo=titulo;
        this.autor=autor;
        
    }
    
    public Libro(String titulo, String autor, int numeroPaginas) {
        
        this.titulo=titulo;
        this.autor=autor;
        this.numeroPaginas=numeroPaginas;
        
    }
    
    public void mostrarInformacion() {
        
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Numero de paginas: " + numeroPaginas);
        
    }
    
}
