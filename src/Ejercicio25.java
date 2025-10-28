import java.util.Scanner;

public class Ejercicio25 {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Ingrese un numero para invertirlo");
            int numero = sc.nextInt();
            int numeroInvertido = 0;

            while (numero != 0) {
                int dig = numero % 10;
                numeroInvertido = numeroInvertido * 10 + dig;
                numero = numero/10;
            }
            System.out.println("El numero invertido es: "+numeroInvertido);

            sc.close();
        }

    }
}
