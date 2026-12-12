import java.util.Scanner;

public class SentenciaSwitchCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa el mes entre 1 y 12: ");
        int mes = sc.nextInt();
        String nombreMes = null;

        switch(mes){
            case 1:
                nombreMes = "Enero";
                break;
            case 2:
                nombreMes = "Febrero";
                break;
            case 3:
                nombreMes = "Marzo";
                break;
            case 4:
                nombreMes = "abril";
                break;
            case 5:
                nombreMes = "mayo";
                break;
            case 6:
                nombreMes = "junio";
                break;
            case 7:
                nombreMes = "julio";
                break;
            case 8:
                nombreMes = "agosto";
                break;
            case 9:
                nombreMes = "septiembre";
                break;
            case 10:
                nombreMes = "octubre";
                break;
            case 11:
                nombreMes = "nomviembre";
                break;
            case 12:
                nombreMes = "diciembre";
                break;
            default:
                nombreMes = "indefinido";
        }
        System.out.println("Nombre mes " + nombreMes);


        char num = 'z';
        switch(num){
            case '0':
                System.out.println("El num es cero");
                break;
            case '1':
                System.out.println("El numero es uno");
                break;
            case '2':
                System.out.println("El numero es dos");
                break;
            case '3':
                System.out.println("El numero es tres");
                break;
            case 'a':
                System.out.println("El caracter a");
                break;
            default:
                System.out.println("Numero o caracter desconocido");
        }

        String nombre = "carlos";
        switch (nombre){
            case "admin":
                System.out.println("Hola admin, bienvenido");
                break;
            case "levi":
                System.out.println("Hola Levi! ");
                break;
            case "pepe":
                System.out.println("Hola pepe");
                break;
            default:
                System.out.println("Ususario desconocido! ");
        }
    }
}
