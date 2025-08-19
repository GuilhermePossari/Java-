import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args){
        System.out.println("Insira o seu nome: ");
        Scanner entrada = new Scanner(System.in);
        String nome = entrada.nextLine();

        System.out.println("Insira quantas vezes deseja printar seu nome: ");
        int vezes = entrada.nextInt();

        for(int i = 0; i < vezes; i++){
            System.out.println(nome);
        }
        entrada.close();
    }
}
