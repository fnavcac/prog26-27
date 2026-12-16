
package modelo;

/**
 *
 * @author 09_1DAW, 03_1DAW
 */
public class Ruta {
    
    private String nombre;
    private double disKilometro;
    private double desnivel;
    private Dificultad d1;
    
    private static int numRutas=0;
    
    public Ruta(String nombre, double disKilometro, double desnivel, Dificultad d1) {
        
        this.nombre=nombre;
        setDisKilometro(disKilometro);
        setDesnivel(desnivel);
        this.d1=d1;
        
        numRutas++;
        
    }
    
    
    
    public void mostrarInformacion() {
        
        System.out.println("\nNombre: "+nombre+"\nDistancia en kilometros: "+getDisKilometro()+"\nDesnivel: "+desnivel+"\nDificultad: "+d1);
        
    }

   
    public void setDisKilometro(double disKilometro) {
        if(disKilometro>0) this.disKilometro = disKilometro;
        else {
            
            System.out.println("No es una distancia valida, se inicializa a 0");
            
        }
    }

   
    public void setDesnivel(double desnivel) {
        if(desnivel>0) this.desnivel = desnivel;
        else {
            
            System.out.println("No es un desnivel valido, se inicializa a 0");
            
        }
    }
    
    

    public static int getNumRutas() {
        return numRutas;
    }

    
    public double getDisKilometro() {
        return disKilometro;
    }
    
    
    
}
