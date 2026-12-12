public class SentenciaFor {
    public static void main(String[] args) {

        // Siclo incremental con for
        System.out.println("For incremental");
        for(int i = 0; i < 5; i++){
            System.out.println("i = " + i);
        }

        // Ciclo decremental con for
        System.out.println("\nFor decremental");
        for (int i = 10; i >= 0; i--){
            System.out.println("i = " + i);
        }

        // Ciclo for con dos parametros
        // condicion de para cuando i sea incremental y j decremental y ambos llegen a 5 pase algo
        System.out.println("\nFor con dos variables con incremento y decremento a la ves");
        for (int i=1, j=10; i < j ; i++, j--){
            System.out.println(i + " - " + j );
        }

        // Ciclo para imprimir numeros impares
        System.out.println("\nFor que trae numeros inpares");
        for(int i = 0; i <= 10; i++) {
            if(i % 2 == 0){
                continue;
            }
            System.out.println("i = " + i);
        }

        // Ciclo para imprimir numeros pares
        System.out.println("\nFor que trae numeros pares");
        for(int i = 0; i <= 10; i++) {
            if( !(i % 2 == 0) ){
                continue;
            }
            System.out.println("i = " + i);
        }
    }
}
