
package ejercicio7;

/**
 *
 * @author 03_1DAW
 */

public class Temperatura {
    
    // Atributos
    
    double celsius;
    
    String unidad;
    
    
    // Metodos
    
    void mostarTemperatura() {
        
        System.out.println("Hay una temperatura de " + celsius + " " + unidad);
        
        //System.out.println("Hay una temperatura de " + convertirAFahrenheit() + " " + unidad);
        
    }
    
    boolean esTemperaturaNegativa() {
        
        boolean esNegativa = false;
        
        if (celsius <= 0) esNegativa = true;
        
        return esNegativa;
        
    }
    
    double convertirAFahrenheit() {
        
        double fahrenheit;
        
        unidad = "fahrenheit";
        
        fahrenheit = celsius * (9.0/5.0) + 32;
        
        return fahrenheit;
        
    }
    
}
