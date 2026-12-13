import javax.swing.*;

public class SentenciaForArreglo {
    public static void main(String[] args) {

        //String[] nombres = new String[6];
        String[] nombres = {"Levi", "Pepe", "Maria", "Paco", "Lalo", "Adriana","Pato", "Pepa"};
        int count = nombres.length;
        for(int i = 0; i < count; i++){ // for(int i = 0; i <= count-1; i++)
            if(nombres[i].toLowerCase().contains("LEVI".toLowerCase()) ||
                nombres[i].toLowerCase().contains("PEPA".toLowerCase())){
                continue;
            }
            System.out.println(i + " - " +nombres[i]);
        }

        String buscar = JOptionPane.showInputDialog("Ingrese un nombre: ");
        System.out.println("buscar = " + buscar);

        boolean encontrado = false;
        for(int i = 0 ; i < count; i++) {
            if(nombres[i].equalsIgnoreCase(buscar)){
                encontrado = true;
                break;
            }
            System.out.println("nombres = " + nombres[i]);
        }
        if(encontrado){
            JOptionPane.showMessageDialog(null, buscar + " fue encontrado");
        } else {
            JOptionPane.showMessageDialog(null, buscar + " NO existe en el sistema!");
        }
    }
}
