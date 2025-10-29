// Gustavo Muniz Ruiz
import java.util.Scanner;
public class ex6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] vetorA = new int[4];
        int[] vetorB = new int[7];
        int[] vetorC = new int[11];
        System.out.println("Digite os elementos do vetor A:");
        for (int i = 0; i < vetorA.length; i++) {
            vetorA[i] = entrada.nextInt();
        }
        System.out.println("Digite os elementos do vetor B:");
        for (int i = 0; i < vetorB.length; i++) {
            vetorB[i] = entrada.nextInt();
        }
        for (int i = 0; i < vetorA.length; i++) {
            vetorC[i] = vetorA[i];
        }
        for (int i = 0; i < vetorB.length; i++) {
            vetorC[vetorA.length + i] = vetorB[i];
        }
        System.out.println("vetor A");
        for (int valor : vetorA){
            System.out.println(valor + " ");
        }
        System.out.println("vetor B");
        for (int valor : vetorB) {
            System.out.println(valor + " ");
        }
        System.out.println("Vetor C :");
        for (int i = 0; i < vetorC.length; i++) {
            System.out.print(vetorC[i] + " ");
        }
    }
}