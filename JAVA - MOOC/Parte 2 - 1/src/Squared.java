import java.util.Scanner;

public class Squared {

    public static int Squared(int a){
        return a*a;
    }

    public static void main(String[] args){
        System.out.println("Insira um número: ");
        Scanner entrada = new Scanner(System.in);
        int num = entrada.nextInt();
        int quadrado = Squared(num);
        System.out.println("Seu número ao quadrado é " + quadrado);

        entrada.close();
    }
}
