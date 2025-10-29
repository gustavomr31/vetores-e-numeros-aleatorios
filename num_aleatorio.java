// Gustavo Muniz Ruiz
import java.util.Random;
public class num_aleatorio {
    public static void main(String[] args) {
        int [] numeros = new int[10];
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            numeros[i] = 1 + random.nextInt(9 + 1);
            System.out.println(numeros[i]);
        }
        int num = numeros[0];
        for (int i = 0; i < 10; i++){
            if (numeros[i] < num){
                num=numeros[i];
                System.out.println( "  O numero menor é " + numeros[i]);

            }
        }


    }
}