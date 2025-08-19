import java.util.Scanner;

public class Cadastro {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        Livro[] livro = new Livro[2];

        for(int i = 0; i < 2; i++){
            System.out.println("Insira o nome do livro: ");
            String nome = entrada.nextLine();

            System.out.println("Insira o autor do livro: ");
            String autor = entrada.nextLine();

            System.out.println("Insira o ano em que o livro foi publicado: ");
            int ano = entrada.nextInt();

            System.out.println("Insira a quantidade de paginas do livro: ");
            int quantidade = entrada.nextInt();
            entrada.nextLine();

            livro[i] = new Livro(nome, autor, ano, quantidade);
        }

        for(int i = 0; i < 2; i++){
            livro[i].exibirLivro();
        }

        entrada.close();
    }
}