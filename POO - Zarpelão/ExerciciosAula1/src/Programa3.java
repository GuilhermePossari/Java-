import java.util.Scanner;
public class Programa3 {
    public static void main(String[] args){

        Scanner s = new Scanner(System.in);
        String nome = s.nextLine();

        System.out.println("Insira seu nome: ");
        nome = s.nextLine();
        int number, i = 0;
        System.out.println("Insira quantas vezes deseja printar seu nome: ");
        number = s.nextInt();

        while (i < number){
            System.out.println(nome);
            i++;
        }
    }
}

