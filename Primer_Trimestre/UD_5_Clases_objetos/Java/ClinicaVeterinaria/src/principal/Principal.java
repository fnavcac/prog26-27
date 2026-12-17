
package principal;

import java.util.Scanner;
import utilidades.GeneradorCodigo;

import modelo.*;

/**
 *
 * @author 03_1DAW
 */

/*

UML

1. El simbolo (-) private y (+) public, indica la visibilidad que tiene el atributo
o el metodo. Private es que se puede acceder unicamente desde la misma clase,
public indica que se puede acceder desde cualquier clase. Tambien existe por
defecto (nada) y protected. El constructor del enum TipoAnimal tiene visibilidad
privada para evitar que se pueda crear desde una clase exterior.

2. La principal diferencia es que idConsulta pertenece al objeto (instancia de
clase) y contadorConsulta pertenece a la clase (Es estatico). Para acceder a
contadorConsulta no es necesario crear una instancia.

3. Los metodos constructores que no devuelven nada, tienen el mismo nombre que
la clase pero aceptan un numero diferente de parametros. Ambos son publicos.
 + Mascota(String, TipoAnimal, int, double)
 + Mascota(String, TipoAnimal)
Aportan mayor flexibilidad en la creacion de instancias de clases.

4. Una consulta tiene veterinario y mascota, a su vez una mascota tiene un tipo
animal. Veterinario y mascota son atributos de consulta, y tipo de animal es
un atributo de mascota.


PARTE 4

Mascota m1 = new Mascota("Toby", TipoAnimal.PERRO);
Mascota m2 = m1;
Mascota m3 = new Mascota("Luna", TipoAnimal.GATO);
m2 = m3;
m2.setEdad(4);
System.out.println(m1.getEdad());
System.out.println(m3.getEdad());

1. Se han instanciado 2 objetos Mascota en memoria, el que se crea con m1 y m3.
Se instancian unicamente 2 objetos porque se utiliza la palabra clave new.
Mientras que con m2=m1 y m2=m3 hacen referencia a las direcciones de memoria
que se han creado para los objetos antes.

2. Se imprimen 0 para m1.getEdad() y 4 para m3.getEdad()
Se pierde la referencia de memoria de m2 a m1 por lo tanto no modifica el
atributo edad (Por defecto 0), mientras que en m3 al principio es el valor
por defecto y como la referencia de m2 cambia a la de m3, se modifica el
atributo edad a 4.

*/

public class Principal {
    
    public static void main(String[] args) {
        
        GeneradorCodigo gc1 = new GeneradorCodigo();
    
        System.out.println(gc1.generarCodigo());
        
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Introduce el nombre de la mascota:");
        
        String nombre = entrada.nextLine();
        
        System.out.println("Introduce el tipo de animal: (1 PERRO 2 GATO 3 AVE 4 EXOTICO Otro numero sera PERRO)");

        int tipoAnimal = entrada.nextInt();
        
        TipoAnimal tipo;
        
        switch (tipoAnimal) {
            
            case 1:
                tipo = TipoAnimal.PERRO;
                break;
            
            case 2:
                tipo = TipoAnimal.GATO;
                break;
                
            case 3:
                tipo = TipoAnimal.AVE;
                break;
                
            case 4:
                tipo = TipoAnimal.EXOTICO;
                break;
                
            default:
                tipo = TipoAnimal.PERRO;
           
        }
        
        
        System.out.println("Introduce la edad:");
        
        int edad = entrada.nextInt();
        
        System.out.println("Introduce el peso:");
        
        int peso = entrada.nextInt();
        
        
        Mascota mas1 = new Mascota(nombre, tipo, edad, peso);
        
        Mascota mas2 = new Mascota(nombre, tipo);
        
        Veterinario vet1 = new Veterinario("fran", "0007");
        
        Veterinario vet2 = new Veterinario("ana", "0099");
        
        Consulta con1 = new Consulta(mas1, vet1, true);
        
        Consulta con2 = new Consulta(mas2, vet2, false);
        
        System.out.println("\n\nAqui empieza la informacion de las consultas");
        // Mostramos la primera consulta
        con1.mostrarResumen();
       // Mostramos la segunda consulta
        con2.mostrarResumen();
        
        
        System.out.println("\n\nValidacion de datos");
        
        System.out.println("Peso");
        
        System.out.println(mas2.getPeso());
        
        mas2.setPeso(-3.5);
        
        System.out.println(mas2.getPeso());
        
        
        System.out.println("\n\nDatos estaticos");
        
        System.out.println("Total veterinarios: " + Veterinario.getTotalCeterinarios());
        
        System.out.println("Total consultas: " + Consulta.getTotalConsultas());
        
    }
    
}
