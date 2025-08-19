import java.util.Scanner;

public class Conversation {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Olá! Tudo bem?");
        String conversa1 = leitor.nextLine();
        System.out.println("Tudo certo. Pra qual time você torce?");
        String conversa2 = leitor.nextLine();
        System.out.println("Eu também. Até mais.");
        String conversa3 = leitor.nextLine();

        System.out.println(conversa1);
        System.out.println(conversa2);
        System.out.println(conversa3);
    }
}