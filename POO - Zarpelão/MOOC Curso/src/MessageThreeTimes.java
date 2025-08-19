import java.util.Scanner;

public class MessageThreeTimes{
    public static void main(String[] args){
        Scanner leitor = new Scanner (System.in);
        System.out.println("Insira uma frase: ");
        String message = leitor.nextLine();
        System.out.println(message);
        System.out.println(message);
        System.out.println(message);
    }
}

