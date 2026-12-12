import java.util.Scanner;

public class SentenciaSwitchCaseNumDiasMes {
    public static void main(String[] args) {
        // Determinar los meses que tienen 30 dias
        Scanner sc = new Scanner(System.in);
        int numeroDias = 0;

        System.out.println("Ingresa el mes del 1 - 12: ");
        int mes = sc.nextInt();
        System.out.println("Ingresa el año (YYYY): ");
        int anio = sc.nextInt();

        // A esta estructura la definifinimos como un tipo or ya que multiples casos se evaluan envueltos en un break
        switch(mes) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                numeroDias = 31;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                numeroDias = 30;
                break;
            case 2:
                if(anio % 400 == 0 || ((anio % 4 == 0) && !(anio % 100 == 0))) {
                    numeroDias = 29;
                }else {
                    numeroDias = 28;
                }break;
            default:
                numeroDias = 0;
        }
        System.out.println("numero de dias = " + numeroDias);
    }
}
