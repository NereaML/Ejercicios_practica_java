import java.util.Scanner;

public class Class08CalculoSalario {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int horasSemanales = 0;
        int kilometros = 0;
        int horasExtra = 0;
        int importHora = 0;
        int salarioBase = 0;
        int salarioExtra = 0;
        String dieta;
        String retencion;
        double iva = 0;

        System.out.println("Introduce las horas semanales: ");
        String dato = teclado.nextLine();
        horasSemanales = Integer.parseInt(dato);
        System.out.println("Ingrese el importe por hora: ");
        dato = teclado.nextLine();
        importHora = Integer.parseInt(dato);
        System.out.println("Ingrese los kilometros: ");
        dato = teclado.nextLine();
        kilometros = Integer.parseInt(dato);


        if( horasSemanales > 36){
            horasExtra = horasSemanales - 36;
            salarioBase = 36 * importHora;
            salarioExtra = horasExtra * (importHora + 2);
            salarioBase = salarioBase + salarioExtra;
        } else{
            salarioBase = horasSemanales * importHora;
        }


        if (kilometros > 101 && kilometros < 900) {
            dieta = "NACIONAL";
        } else if (kilometros > 900) {
            dieta = "INTERNACIONAL";
        } else {
            dieta = "PROVINCIAL";
        }


        if (salarioBase <= 250) {
            retencion = "0%";
        } else if ( salarioBase > 500){
            retencion = "50%";
        }else {
            retencion = "20%";
        }

        iva = salarioBase * 0.16;

        System.out.println("Horas trabajadas: " + horasSemanales);
        System.out.println("HOras extra: " + horasExtra);
        System.out.println("Importe hora: " + importHora);
        System.out.println("Kilometros: " + kilometros);
        System.out.println("Destino: " + dieta);
        System.out.println("Retención: " + retencion);
        System.out.println("Salario Base: " + salarioBase);
        System.out.println("Salario extra:  " + salarioExtra);
        System.out.println("Iva (16%): " + iva);
        System.out.println("-----------------------");
        System.out.println("Salario total: " + (salarioBase - iva));

        
    }
    
}




   