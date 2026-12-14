
package matematicas;

/**
 *
 * @author fran
 */

public class Conversiones {
    
    /**
     * 
     * @param celsius
     * @return 
     */
    public static double celsiusAFahrenheit(double celsius) {
        
        double fahrenheit = (celsius * (9/5)) + 32;
        
        return fahrenheit;
        
    }
    
    /**
     * 
     * @param fahrenheit
     * @return 
     */
    public static double fahrenheitACelsius(double fahrenheit) {
        
        double celsius = (fahrenheit - 32) * (5/9);
        
        return celsius;
        
    }
    
    /**
     * 
     * @param celsius
     * @return 
     */
    public static double celsiusAKelvin(double celsius) {
        
        double kelvin = celsius + 273.15;
        
        return kelvin;
        
    }
    
    /**
     * 
     * @param kilometros
     * @return 
     */
    public static double kilometrosAMillas(double kilometros) {
        
        if(kilometros < 0) return 0;
        
        double millas = kilometros * 0.621371;
        
        // Otra forma es kilometros / 1.609344
        
        return millas;
                
    }
    
    /**
     * 
     * @param euros
     * @return 
     */
    public static double eurosACentimos(double euros) {
        
        return Math.round(euros*100);
        
    }
}
