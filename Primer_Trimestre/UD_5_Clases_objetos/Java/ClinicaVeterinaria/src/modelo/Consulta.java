
package modelo;

/**
 *
 * @author 03_1DAW
 */
public class Consulta {
    
    private int idConsulta;
    private Mascota mascota;
    private Veterinario veterinario;
    private boolean urgente;
    private static int contadorConsultas = 0;
    public static final double RECARGO_URGENCIA = 15;
    
    public Consulta(Mascota mascota, Veterinario veterinario, boolean urgente) {
        
        this.mascota=mascota;
        this.veterinario=veterinario;
        this.urgente=urgente;
        
        contadorConsultas++;
        
        this.idConsulta=contadorConsultas;
    }
    
    public double calcularCosteTotal() {
        
        if (urgente==true) {
            
            return mascota.getTipo().getTarifaBase() + RECARGO_URGENCIA;
            
        } else {
            
            return mascota.getTipo().getTarifaBase();
            
        }
        
    }
    
    public void mostrarResumen() {
        
        System.out.println("\nId consulta: " + idConsulta);
        mascota.mostrarInformacion();
        veterinario.mostrarInformacion();
        System.out.println("Urgente: " + urgente);
        System.out.println("Coste total: " + calcularCosteTotal());
        
    }
    
    public static int getTotalConsultas() {
        
        return contadorConsultas;
        
    }
    
}
