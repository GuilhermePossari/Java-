import java.util.Scanner;

public class RegistroEstrelas {
    public static void main(String[] args){
        Estrela estrela1 = new Estrela();
        Estrela estrela2 = new Estrela();
        Estrela estrela3 = new Estrela();
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o nome do estrela: ");
        estrela.nome = entrada.nextLine();

        System.out.println("Digite o tipo do estrela: ");
        estrela.tipo = entrada.nextLine();

        System.out.println("Digite a distância da estrela: ");
        estrela.distância = entrada.nextInt();

        Estrela.setEstrela(estrela.nome, estrela.tipo, estrela.distância);
        Estrela.exibirDetalhes();
        int count = Estrela.obterContadorEstrelas();
    }
}
