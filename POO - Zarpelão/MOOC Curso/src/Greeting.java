import java.util.Scanner;

public class Greeting {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        System.out.println("Insira seu nome: ");
        String nome = leitor.nextLine();
        System.out.println("Hi " + nome);
    }
}
