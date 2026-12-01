
package ejercicio8;

/**
 *
 * @author 03_1DAW
 */

public class Libro {
    
    // Atributos
    String titulo;
    
    String autor;
    
    int numeroPaginas;
    
    double precio;
    
    
    // Metodos
    void mostrarInformacion() {
        
        System.out.println("\nTiulo: " + titulo);
        
        System.out.println("Autor: " + autor);
        
        System.out.println("Numero de paginas: " + numeroPaginas);
        
        System.out.println("Precio: " + precio);
        
    }
    
    boolean esLibroExtenso() {
        
        boolean esExtenso = false;
        
        if(numeroPaginas > 300) esExtenso = true;
        
        return esExtenso;
        
    }
    
    void aplicarDescuento(double porcentaje) {
        
        precio = precio - (precio * porcentaje);
        
    }
    
}
