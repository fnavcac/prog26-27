
package ejercicio39;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {
        
        Usuario usu1 = new Usuario("fran");
        Usuario usu2 = new Usuario("ana");
        Usuario usu3 = new Usuario("juan");
        Usuario usu4 = new Usuario("manolo");
        Usuario usu5 = new Usuario("maria");
        
        
        usu1.mostrarInformacion();
        usu2.mostrarInformacion();
        usu3.mostrarInformacion();
        usu4.mostrarInformacion();
        usu5.mostrarInformacion();
        
        
        System.out.println("\nNumero total de usuarios: " + Usuario.getTotalUsuarios());
        
    }
      
}
