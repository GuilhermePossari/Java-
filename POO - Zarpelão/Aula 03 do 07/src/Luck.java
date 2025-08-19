import java.util.Scanner;

public class Luck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Digite um número: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println(nome);
        }
        sc.close();
    }
}
