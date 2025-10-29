// Gustavo Muniz Ruiz
import java.util.Scanner;
public class ex3 {
    public static void main(String[] args) {
        String [] nomes = new String [5];
        Scanner entrada = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            System.out.println("Digite os nomes "+(i+1)+":");
            nomes [i] = entrada.nextLine();
        }
        for (int i = 4; i >= 0; i--){
            System.out.println("Nomes do ultimo para o primeiro "+(i+1)+nomes[i]);
        }
        System.out.println("O primeiro nome é " + nomes[0]);
        System.out.println("O ultimo nome é " + nomes[4]);


        }

    }
