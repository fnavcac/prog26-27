
package ejercicio10;

/**
 *
 * @author fran
 */

public class Rectangulo {
    
    private double base;
    
    private double altura;
    
    /**
     * Crea un ractangulo con la base y la altura dada
     * @param base
     * @param altura 
     */
    public Rectangulo(double base, double altura) {
        
        this.base=base;
        this.altura=altura;
        
    }
    
    public double getBase() {
        
        return base;
        
    }
    
    public double getAltura() {
        
        return altura;
        
    }
    
    public void setBase(double base) {
        
        this.base=base;
        
    }
    
    public void setAltura(double altura) {
        
        this.altura=altura;
        
    }
    
    public double calcularArea() {
        
        return base*altura;
        
    }
    
    public double calcularPerimetro() {
        
        return (2*base) + (2*altura);
        
    }
    
    public boolean esCuadrado() {
        
        return (base==altura);
        
    }
    
    public void mostrarInformacion() {
        
        System.out.println("Base: " + base + "\nAltura: " + altura + "\nArea: " + this.calcularArea() + "\nPerimetro: " + this.calcularPerimetro());
        
    }
    
}
