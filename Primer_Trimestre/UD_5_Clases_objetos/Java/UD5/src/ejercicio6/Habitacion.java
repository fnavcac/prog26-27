
package ejercicio6;

/**
 *
 * @author fran
 */

public class Habitacion {
    
    // Atributos
    int numero;
    String tipo;
    double precioNoche;
    boolean ocupado;
    
    // Metodos
    void reservarHabitacion() {
        
        ocupado = true;
        
    }
    
    void liberarHabitacion() {
        
        ocupado = false;
        
    }
    
    void consultarDisponibilidad() {
        
        System.out.println("Esta ocupada? " + ocupado);
        
    }
    
    void calcularPrecioEstancia(int duracion) {
        
        double precioTotal = duracion * precioNoche;
        
        System.out.println("Saldria a " + precioTotal + " su estancia.");
        
    }
    
    // Cambiaria el atributo booleano ocupado al reservar o liberar una habitacion
    
}
