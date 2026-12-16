
package modelo;

/**
 *
 * @author 09_1DAW, 03_1DAW
 */
public class Ciclista {
   
    //Atributos
    private String nombre;
    private int edad;
    private Bicicleta bicicleta;
    private static int numCiclistas=0;
    
    public Ciclista(String nombre,int edad,Bicicleta bicicleta) {
        this.nombre = nombre;
        setEdad(edad);
        this.bicicleta = bicicleta;
        
        numCiclistas++;
    }
    
    public void mostrarInformacion() {
        
        System.out.println("\nNombre: "+nombre+"\nEdad: "+edad+"\nBicicleta: ");
        bicicleta.mostrarInformacion();
        
    }

    public static int getNumCiclistas() {
        return numCiclistas;
    }

    public void setEdad(int edad) {
        if(edad>16) this.edad = edad;
        else System.out.println("La edad no es valida (>16), se inicializa a 0");
    }
    
    
    
}
