package Lavadero;



public class Main {
    static Carros [] lavadero = new Carros[10] ;

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        int espacios = 10;
            //Array arreglo;

            Carros carroMile = new Carros("MCG922", "ford", "rojo rubí", 5);
            Carros carroCaro = new Carros("MCG921", "renauld", "rojo ", 5);
            Carros carroMate = new Carros("MCG923", "chevrolet", "azul", 5);
            Carros carroHele = new Carros("MCG925", "bmw", "negro", 5);
            Carros carroCami = new Carros("MCG927", "nisan", "gris", 3);
            ingresarVehiculo(carroMile);
            ingresarVehiculo(carroCaro);
            imprimirLavadero();
            ingresarVehiculo(carroMate);
            ingresarVehiculo(carroHele);
            ingresarVehiculo(carroCami);
            salidaVehiculo("MCG922");
            Carros carroMama=new Carros("smc123", "chevrolet", "blanco", 5);
            ingresarVehiculo(carroMama);
            imprimirLavadero();
            salidaVehiculo("ACG922");
            //System.out.print(Lavadero);
            //System.out.println("Ingresa el carro a lavado");
            //System.out.println(carros.lava("Maca"));

    }
    //Método para ingresar un vehículo al lavadero /estructura del metodo/
    public static boolean ingresarVehiculo (Carros pichiriloMetodo){
        for (int i = 0; i < lavadero.length; i++) {
            if(lavadero[i] == null){
                lavadero[i]=pichiriloMetodo;
                System.out.println("Ingresa el carro con EXITO");
                return true;
            }
        }
        System.out.println("No quedan mas cupos, Lo sentimos :(");
        return false;
    }
    public static boolean salidaVehiculo (String placa){
        for (int i = 0; i < lavadero.length; i++) {
            if (lavadero[i]!=null && lavadero[i].placa.equals(placa)) {
                    lavadero[i] = null;
                    System.out.println("El carro sale de forma exitosa");
                    return true;
            } // El && se usa en estructuras if con boolean cuando se evaluan las condiciones. Si la primer condicion es false, no evalúa la segunda. y el operador
            //& evalua ambos lados incluso si es falso.
        }
        System.out.println("El carro no existe en el lavadero");
        return false;
    }

public static void imprimirLavadero(){
    for (int i = 0; i < lavadero.length; i++) {
        if(lavadero[i]!=null){
            System.out.println("Parqueadero en la posicion:"+i+","+ lavadero[i].info());
        }
        else {
            System.out.println("Lavadero en posicion "+i+" vacio");
        }


    }

}
}