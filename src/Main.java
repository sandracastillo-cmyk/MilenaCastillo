import vehiculo.Moto;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome! Milena ");

        System.out.println("Nueva version");

        int numero = 666;
        String nombre = "Milena";
        char sexo ='F';
        boolean vivo = true;
        Moto laNegra = new Moto(1200, "MCG123","rojo rubi");
        System.out.println("Creada la negra");
        System.out.println(laNegra.vida("Maca"));

    }

}