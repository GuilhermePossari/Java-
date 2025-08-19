import java.util.Scanner;

public class ParOuImpar {
    public static void main(String[] args){
       Scanner entrada = new Scanner (System.in);

        System.out.println("Digite um número: ");
        int num = entrada.nextInt();

        System.out.println(num % 2 == 0 ? "Par" : "Ímpar");

        entrada.close();
    }
}
