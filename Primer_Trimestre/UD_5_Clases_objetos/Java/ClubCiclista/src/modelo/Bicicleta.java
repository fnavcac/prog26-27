package modelo;

/**
 *
 * @author 09_1DAW, 03_1DAW
 */
public class Bicicleta {
    //Atributos 

    private String marca;
    private String modelo;

    private TipoBicicleta b1;
    
    private double peso;

    public Bicicleta(String marca,String modelo,double peso,TipoBicicleta tipoBicicleta) {
        this.marca = marca;
        this.modelo = modelo;
        this.peso = peso;
        this.b1 = tipoBicicleta;
    }
    
    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }
    
    public double getPeso(){
        return peso;
    }
    
    public void mostrarInformacion(){
        System.out.println("\nMarca: "+marca+"\nModelo: "+modelo+"\nTipo de bicicleta: "+b1+"\nPeso: "+peso);
    }

    public TipoBicicleta getB1() {
        return b1;
    }
    
}
