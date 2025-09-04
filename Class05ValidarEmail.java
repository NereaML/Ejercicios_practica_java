import java.util.Scanner;

public class Class14ValidarEmail {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca su email: ");
        String correo = teclado.nextLine();


        if(correo.contains("@") == false){
            System.out.println(" El email no es correcto, no has metido un @");
            correo = teclado.nextLine();
        } else if (correo.startsWith("@") == true){
            System.out.println(" El email no es correcto");

        } else if (correo.endsWith("@") == true) {
            System.out.println(" El email no es correcto, tiene @ al final");

        } else if (correo.indexOf("@") != correo.lastIndexOf("@")){
            System.out.println(" El email no es correcto, hay mas de un @");

        } else if(correo.indexOf(".") == -1){
            System.out.println(" El email no es correcto");
            
        } else if (correo.indexOf(".") < correo.indexOf("@")){
            System.out.println(" El email no es correcto, no hay punto despues del @");

        } else if(correo.length() -3 != correo.lastIndexOf(".")  && correo.length() - 4  != correo.lastIndexOf(".") ){
            System.out.println(" El email no es correcto");

            //otra forma dentro del ultimo else: 
            //int ultimoPunto = correo.lastIndexOf(".");
            //String dominio = correo.substring(ultimoPunto + 1);
            // if(dominio.length() >=2 && dominio.lenght() <= 3){
            //system.... es correcto} else {no es correcto}

        } else{
            System.out.println("El email es correcto");
        }
    }
    
}

// if (correo.length() - correo.lastIndexOf(".") - 1 >= 2 && correo.length() - correo.lastIndexOf(".") - 1 <= 3) { otra forma










 




   