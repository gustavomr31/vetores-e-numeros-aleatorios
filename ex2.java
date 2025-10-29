// Gustavo Muniz Ruiz
import java.util.Scanner;
public class ex2 {
    public static void main(String[] args) {
        int[] numeros = new int[10];
        Scanner entrada = new Scanner(System.in);
        for (int i = 0; i < 10; i++) {
            System.out.println(" digite o numero " + (i + 1) + ":");
            numeros[i] = entrada.nextInt();
        }
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println("os numeros pares é :" + numeros[i]);
            }

        }
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 != 0) {
                System.out.println("os numeros impar é :" + numeros[i]);
            }


        }


    }
}




