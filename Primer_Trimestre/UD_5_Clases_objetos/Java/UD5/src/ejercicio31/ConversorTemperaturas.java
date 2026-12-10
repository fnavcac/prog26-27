
package ejercicio31;

/**
 *
 * @author 03_1DAW
 */

public class ConversorTemperaturas {
        
    public static double celsiusAFahrenheit(double celsius) {
        
        double fahrenheit = (celsius * (9/5)) + 32;
        
        return fahrenheit;
        
    }
    
    public static double fahrenheitACelsius(double fahrenheit) {
        
        double celsius = (fahrenheit - 32) * (5/9);
        
        return celsius;
        
    }
    
    public static double celsiusAKelvin(double celsius) {
        
        double kelvin = celsius + 273.15;
        
        return kelvin;
        
    }
    
}
