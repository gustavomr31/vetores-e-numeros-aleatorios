// Gustavo Muniz Ruiz
import java.util.Scanner;
public class ex4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int [] numerosA = new int[5];
        int [] numerosb = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.println("Digite os numeros do vetor A"+i);
            numerosA [i] = entrada.nextInt();
        }
        for (int i = 0; i < 5; i++){
             numerosb[i] = numerosA[i]*3;
        }
        System.out.println("Vetor B (elementos do vetor A multiplicados por 3):");
        for (int i = 0; i < 5; i++) {
            System.out.println(numerosb[i]);
        }

    }
}
