import java.util.Scanner;

public class Story{
    public static void main(String[] args){
        Scanner livro = new Scanner (System.in);
        System.out.print("Vou-lhe contar uma história. Qual o nome do personagem? ");
        String nome = livro.nextLine();

        System.out.print("Agora, qual o seu emprego? ");
        String emprego = livro.nextLine();

        System.out.println("Once upon a time there was " + nome + ", who was a " + emprego);
        System.out.println("On the way to work, " + nome + " reflected on life.");
        System.out.println("Perhaps " + nome + " will not be a " + emprego +" forever");
    }
}