
package ejercicio16;

/**
 *
 * @author fran
 */

public class Main {
    
    public static void main(String[] args) {

        Persona persona1 = new Persona();

        persona1.nombre = "Ana";
        persona1.edad = 20;

        Persona persona2 = persona1;

        persona2.nombre = "María";
        persona2.edad = 25;

        System.out.println(persona1.nombre);
        System.out.println(persona1.edad);

    }
    
    
    // 1. Se han creado 2 objetos Persona
    
    // 2. 1 variable de referencia
    
    // 3. El nombre y la edad del objeto persona1, Maria y 25
    
    // 4. Porque los objetos son por referencia, no por valor
    
    // 5. Que se cambia el de persona1 y persona2 porque hacen referencia al mismo objeto

}

class Persona {
    
    String nombre;
    
    int edad;

    void saludar() {
        System.out.println("Hola, soy " + nombre);
        System.out.println("Tengo " + edad + " años");
    }

}

