
package ejercicio48;

/**
 *
 * @author fran
 */
public class Principal {
    
    public static void main(String[] args) {
        
        Pedido p1 = new Pedido(1, "pagado");
        
        Pedido p2 = new Pedido(2, "enVIAdo        ");
        
        p1.mostrarInformacion();
        
        p2.mostrarInformacion();
        
        p1.cambiarEstado("cancelADO          ");
        
        p1.mostrarInformacion();
        
    }
    
}
