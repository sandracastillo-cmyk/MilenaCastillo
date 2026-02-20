package vehiculo;

public class Moto {
    int cilindraje;
    String placa;
    String color;
    public Moto(int cilindraje, String placa, String color)
    {
        this.cilindraje = cilindraje;
        this.placa = placa;
        this.color = color;
    }
    public String vida (String Maca)
    {
        return "Nació ella. ¿Quien? " + Maca;
    }

}
