import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int n1 = entrada.nextInt();

        System.out.println("Insira outro número: ");
        int n2 = entrada.nextInt();

        System.out.println("Insira um terceiro número: ");
        int n3 = entrada.nextInt();

        int sum = n1 + n2 + n3;
        System.out.println("A soma dos números " + n1 + " + " + n2 + " + " + n3 + " é " + sum);

        entrada.close();
    }
}
