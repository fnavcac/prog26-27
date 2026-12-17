
package modelo;

/**
 *
 * @author 03_1DAW
 */
public class Veterinario {
    
    private String nombre;
    private String numeroColegiado;
    private static int totalVeterinarios = 0;
    
    public Veterinario(String nombre, String numeroColegiado) {
        
        setNombre(nombre);
        setNumeroColegiado(numeroColegiado);
        
        totalVeterinarios++;
        
    }

    // Los setters no aparecen en el UML pero prefiero ponerlos para facilidad por si hay que validar
    public String getNombre() {
        
        return nombre;
        
    }

    public void setNombre(String nombre) {
        
        this.nombre = nombre;
        
    }

    public String getNumeroColegiado() {
        
        return numeroColegiado;
        
    }

    public void setNumeroColegiado(String numeroColegiado) {
        
        this.numeroColegiado = numeroColegiado;
        
    }
    
    public void mostrarInformacion() {
        
        System.out.println("\nNombre: " + nombre);
        System.out.println("Numero Colegiado: " + numeroColegiado);
        
    }
    
    public static int getTotalCeterinarios() {
        
        return totalVeterinarios;
        
    }
    
}
