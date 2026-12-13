
package ejercicio18;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {

        Persona persona1 = new Persona();

        persona1.nombre = "Carlos";

        Persona persona2 = persona1;

        Persona persona3 = new Persona();

        persona3.nombre = "Lucía";

        persona2 = persona3;

        persona2.nombre = "Marta";

        System.out.println(persona1.nombre);
        System.out.println(persona2.nombre);
        System.out.println(persona3.nombre);

    }
    
    
    // 1. 3 Objetos
    
    // 2. 1 referencia
    
    // 3. persona1 persona2 y persona3
    
    // 4. Carlos Marta y Lucia
    
    // 5. persona2

}

class Persona {
    
    String nombre;
    
    int edad;

    void saludar() {
        System.out.println("Hola, soy " + nombre);
        System.out.println("Tengo " + edad + " años");
    }

}

