// Gustavo Muniz Ruiz
import java.util.Scanner;
public class ex5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] vetorA = new int[5];
        int[] vetorB = new int[5];
        int[] vetorC = new int[5];
        System.out.println("Digite os elementos do vetor A:");
        for (int i = 0; i < 5; i++) {
            vetorA[i] = entrada.nextInt();
        }

        System.out.println("Digite os elementos do vetor B:");
        for (int i = 0; i < 5; i++) {
            vetorB[i] = entrada.nextInt();
        }
        for (int i = 0; i < 5; i++) {
            vetorC[i] = vetorA[i] - vetorB[i];
        }
        System.out.println("Vetor C:");
        for (int i = 0; i < 5; i++) {
            System.out.print(vetorC[i] + " ");
        }
            }
        }
