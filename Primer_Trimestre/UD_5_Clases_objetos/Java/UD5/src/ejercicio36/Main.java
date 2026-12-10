
package ejercicio36;

/**
 *
 * @author 03_1DAW
 */

public class Main {
    
    public static void main(String[] args) {
        
        PaginaWeb p1 = new PaginaWeb("Pagina 1");
        
        PaginaWeb p2 = new PaginaWeb("Pagina 2");
        
        PaginaWeb p3 = new PaginaWeb("Pagina 3");
        
        
        p1.visitar();
        
        p1.visitar();
        
        p2.visitar();
        
        p3.visitar();
        
        p2.visitar();
        
        System.out.println(PaginaWeb.getVisitas());
        
    }
    
}
