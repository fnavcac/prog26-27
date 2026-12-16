
package modelo;

/**
 *
 * @author 09_1DAW, 03_1DAW
 */
public class Inscripcion {
    //Atributos 
    
    private Ciclista ciclista;
    private Ruta ruta;
    private double velocidadMedia;
    private static int numInscripciones=0;
    
    public Inscripcion(Ciclista ciclista,Ruta ruta,double velocidadMedia){
        this.ciclista = ciclista;
        this.ruta = ruta;
        setVelocidadMedia(velocidadMedia);
        
        numInscripciones++;
    }
    
    public void mostrarInformacion(){
        System.out.println("\nCiclista: ");
        ciclista.mostrarInformacion();
        
        System.out.println("Ruta: ");
        ruta.mostrarInformacion();
        System.out.println("Velocidad media: "+velocidadMedia);
    }
    
    public double CalcularTiempoEstimado(){
        double dis = ruta.getDisKilometro();
        
        double tiempo = dis / velocidadMedia;
        
        return tiempo;
    }

   
    public void setVelocidadMedia(double velocidadMedia) {
        if(velocidadMedia>0) this.velocidadMedia = velocidadMedia;
        else {
            
            System.out.println("No es valida la velocidad, se inicializa a 0");
            
        }
    }

    
    public static int getNumInscripciones() {
        return numInscripciones;
    }
    

}
