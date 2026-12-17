
package modelo;

/**
 *
 * @author 03_1DAW
 */

public class Mascota {
    
    private String nombre;
    private TipoAnimal tipo;
    private int edad;
    private double peso;
    
    public Mascota(String nombre, TipoAnimal tipo, int edad, double peso) {
        
        setNombre(nombre);
        this.tipo = tipo;       
        setEdad(edad);
        setPeso(peso);
        
    }
    
    public Mascota(String nombre, TipoAnimal tipo) {
        
        setNombre(nombre);
        this.tipo=tipo;
        setEdad(0);
        setPeso(1.0);
        
    }

   
    public String getNombre() {
        
        return nombre;
        
    }

    // No aparece en el UML pero por facilidad a la hora de validar prefiero dejarlo
    public void setNombre(String nombre) {
        
        if(nombre == null || nombre.strip().isEmpty()) {
        
            this.nombre="Sin nombre";
        
        } else {
            
            this.nombre = nombre;
            
        }    
        
    }
 
    public TipoAnimal getTipo() {
        
        return tipo;
        
    }
   
    public int getEdad() {
        
        return edad;
        
    }

    
    public void setEdad(int edad) {
        if(edad < 0) {
            
            this.edad=0;
            
        } else {
            
            this.edad = edad;
            
        }
    }

    
    public double getPeso() {
        
        return peso;
        
    }

   
    public void setPeso(double peso) {
        
        if(peso < 0) {
            
            this.peso=0.5;
            
        } else {
            
            this.peso = peso;
            
        }
        
    }
    
    public void mostrarInformacion() {
        
        System.out.println("\nNombre: " + nombre);
        System.out.println("Tipo:" + tipo);
        System.out.println("Edad: " + edad);
        System.out.println("Peso: " + peso);       
        
    }
    
}
