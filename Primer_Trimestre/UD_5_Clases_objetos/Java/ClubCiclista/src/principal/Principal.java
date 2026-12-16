
package principal;

import modelo.*;

import utilidadesciclismo.FormateadorTiempo;

/**
 *
 * @author 03_1DAW
 */
public class Principal {
    
    public static void main(String[] args) {
        
        //TipoBicicleta t1;
        
        Bicicleta b1 = new Bicicleta("marca1", "orbea", 10, TipoBicicleta.CARRETERA);
        Bicicleta b2 = new Bicicleta("marca2(Moto)", "orvea", 20, TipoBicicleta.MONTAÑA);
        
        Ciclista c1 = new Ciclista("fran", 18, b1);
        Ciclista c2 = new Ciclista("carlos", 99, b2);
        
        Ruta r1 = new Ruta("ruta1", 120, 1000, Dificultad.FACIL);
        Ruta r2 = new Ruta("ruta2", 50, 8000, Dificultad.MEDIA);
        
        Inscripcion i1 = new Inscripcion( c1, r1, 40);
        Inscripcion i2 = new Inscripcion( c2, r2, 20);
        
        
        b1.mostrarInformacion();
        b2.mostrarInformacion();
        
        c1.mostrarInformacion();
        c2.mostrarInformacion();
        
        i1.mostrarInformacion();
        i2.mostrarInformacion();
        
        System.out.println("Tiempo estimado: " + i1.CalcularTiempoEstimado());
        System.out.println("Tiempo estimado: " + i2.CalcularTiempoEstimado());
        
        System.out.println("Numero ciclistas: " + Ciclista.getNumCiclistas());
        
        System.out.println("Numero: " +Ruta.getNumRutas());
        
        System.out.println("Inscripcion: " +Inscripcion.getNumInscripciones());
        
        FormateadorTiempo formateador1 = new FormateadorTiempo();
        
        String for1 = formateador1.formatear(i1.CalcularTiempoEstimado());
        String for2 = formateador1.formatear(i2.CalcularTiempoEstimado());
        
        System.out.println("\nTiempo formateado: " +for1);
        System.out.println("Tiempo formateado: " +for2);
    }
    
}
