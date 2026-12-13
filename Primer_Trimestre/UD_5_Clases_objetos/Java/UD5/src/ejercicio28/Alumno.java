
package ejercicio28;

/**
 *
 * @author fran
 */

public class Alumno {
    
    private String nombre;
    private double nota;
    private int edad;
    
    
    public Alumno() {
        
    }
    
    public Alumno(String nombre, double nota, int edad) {
        
        setNombre(nombre);
        setNota(nota);
        setEdad(edad);
        
    }
    
    public String getNombre() {
        
        return nombre; 
        
    }

    public void setNombre(String nombre) {
        
        if(!nombre.isEmpty()) this.nombre = nombre;
        
    }

    public double getNota() {
        
        return nota;
        
    }

    public void setNota(double nota) {
        
        if(nota>=0 && nota <=10) this.nota = nota;
        
    }

    public int getEdad() {
        
        return edad;
        
    }

    public void setEdad(int edad) {
        
        if(edad >=0) this.edad = edad;
    
    }
    
    
    public boolean estaAprobado() {
        
        boolean aprobado=false;
        
        if(nota>=5) aprobado = true;
        
        return aprobado;
        
    }
    
    public void mostrarInformacion() {
        
        System.out.println("\nNombre: " + this.getNombre() + "\n Edad: " + this.getEdad() + "\n Nota: " + this.getNota());
        
    }
    
    
}
