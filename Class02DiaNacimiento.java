import java.util.Scanner;

public class Class07DiaNacimiento {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce el dia en el que naciste (1-31): ");
        String dato = teclado.nextLine();
        int dia = Integer.parseInt(dato);
        System.out.println("Introduce el mes en el que naciste (1-12): ");
        dato = teclado.nextLine();
        int mes = Integer.parseInt(dato);
        System.out.println("Introduce el año en el que naciste: ");
        dato = teclado.nextLine();
        int anio = Integer.parseInt(dato);

        System.out.println("Naciste el: " + dia + "/" + mes + "/" + anio);

        if ( mes == 1){
            mes = 13;
            anio -= 1;
        } else if( mes == 2){  
            mes = 14;
            anio -= 1;  // anio --; // anio = anio - 1
        }
        
        int paso1 = ((mes + 1) * 3) / 5;
        int paso2 = anio / 4;
        int paso3 = anio / 100;
        int paso4 = anio /400;
        int paso5 = dia + (mes * 2) + anio + paso1 + paso2 - paso3 + paso4 + 2;
        int paso6 = paso5 / 7;
        int paso7 = paso5 - (paso6 * 7);

        String diaSemana = "";

        if(paso7 == 0){
            diaSemana = "Sabado";
        }else if(paso7 == 1){
            diaSemana = "Domingo";
        }else if(paso7 == 2){
            diaSemana = "Lunes";
        }else if(paso7 == 3){
            diaSemana = "Martes";
        }else if(paso7 == 4){
            diaSemana = "Miercoles";
        }else if(paso7 == 5){
            diaSemana = "Jueves";
        }else if(paso7 == 6){
            diaSemana = "Viernes";
        }else{
            diaSemana = "Error";
        }

        System.out.println("Que fue " + diaSemana);

        //String[] dias = {"Sábado", "Domingo", "Lunes", "Martes", "Miércoles", "Jueves", "Viernes"};
        //System.out.println("Que fue: " + dias[paso7]);


    }
}