import java.util.Scanner;

public class Danilo {
    public static void main(String[] args) {
        int[] n = new int[10];
        int n2[] = new int[5];

        Scanner entrada = new Scanner(System.in);
        System.out.println("Insira um inteiro: ");
        int n3 = Integer.valueOf(entrada.nextLine());

        for(int i = 0; i < 5; i++){
            n2[i] = n2[i] + i;
            System.out.println(n2[i]);
        }
    }
}