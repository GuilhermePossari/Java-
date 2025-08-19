import java.util.Scanner;

public class Message{
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        System.out.println("Insira o nome que deseja: ");
        String nome = leitor.nextLine();
        System.out.println(nome);
    }
}