import java.util.Scanner;

public class Class05Estaciones {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("Introduzca un número del 1 al 4");
        String dato = teclado.nextLine();
        int numero = Integer.parseInt(dato);
        

        if(numero == 1){
            System.out.println("Es primavera");
        } else if( numero == 2){
            System.out.println("Es verano");
        } else if( numero == 3){
            System.out.println("Es invierno");
        } else if( numero == 4){
            System.out.println("Es otoño");
        } else{
            System.out.println("Error vuelva a intentarlo");
        }
    }
}