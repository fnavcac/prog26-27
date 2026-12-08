
package ejercicio5;

/**
 *
 * @author fran
 */

public class Videojuego {
    
    // Atributos
    String titulo;
    String plataforma;
    int anio;
    double precio;
    boolean disponible;

    // Métodos
    void mostrarInformacion() {
        System.out.println(titulo);
        System.out.println(plataforma);
        System.out.println(anio);
        System.out.println(precio);
        System.out.println(disponible);
    }

    void cambiarPrecio(double nuevoPrecio) {
        precio = nuevoPrecio;
    }

    void marcarDisponible() {
        disponible = true;
    }

    void marcarNoDisponible() {
        disponible = false;
    }

    
}
