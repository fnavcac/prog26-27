
package ejercicio48;

/**
 *
 * @author fran
 */

public class Pedido {
    
    private int numero;
    private EstadoPedido estado;
    
    public Pedido(int numero, String estado) {
        
        this.numero=numero;
        this.estado=EstadoPedido.valueOf(estado.strip().toUpperCase());
        
    }
    
    public void cambiarEstado(String estado) {
        
        this.estado=EstadoPedido.valueOf(estado.strip().toUpperCase());
        
    }
    
    public void mostrarInformacion() {
        
        System.out.println("\nNumero: " + numero);
        System.out.println("Estado pedido: " + estado);
        
    }
    
}
