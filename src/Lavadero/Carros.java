package Lavadero;

public class Carros {
    String placa;
    String marca;
    String color;
    int puertas;
public Carros (String placa, String marca, String color, int puertas) {
    this.placa = placa;
    this.marca = marca;
    this.color = color;
    this.puertas = puertas;

    }

    public String info() {
        return "Placa: "+placa+ ", Marca: "+marca+ ", Color: "+color+ ", Puertas: "+puertas;
    }
}
