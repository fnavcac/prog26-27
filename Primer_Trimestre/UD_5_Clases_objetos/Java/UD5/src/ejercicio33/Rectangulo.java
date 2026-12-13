
package ejercicio33;

/**
 *
 * @author fran
 */

public class Rectangulo {
    
    private double base;
    private double altura;
    
    public Rectangulo(double base, double altura) {
        
        this.base=base;
        this.altura=altura;
        
    }
    
    public double calcularArea() {
        
        double area = base * altura;
        
        return area;
        
    }
    
    public double calcularPerimetro() {
        
        double perimetro = 2 * (base + altura);
        
        return perimetro;
        
    }
    
    public static double calcularArea(double base, double altura) {
        
        double area = base * altura;
        
        return area;
        
    }
    
}
