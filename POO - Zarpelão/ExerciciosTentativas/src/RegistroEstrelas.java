import java.util.Scanner;

public class RegistroEstrelas {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        System.out.println("Quantas estrelas deseja informar: ");
        int numeroEstrelas = entrada.nextInt();

        Estrela[] estrela = new Estrela[numeroEstrelas];

        for(int i = 0; i < numeroEstrelas; i++){
            entrada.nextLine();

            System.out.println("Insira o nome da estrela: ");
            String nome = entrada.nextLine();

            System.out.println("Insira o tipo da estrela: ");
            String tipo = entrada.nextLine();

            System.out.println("Insira a distância da estrela: ");
            int distancia = entrada.nextInt();

            estrela[i] =  new Estrela(nome, tipo, distancia);
        }

        for(int i = 0; i < numeroEstrelas; i++){
            estrela[i].exibirDetalhes();
        }

        int estrelasTotal = Estrela.obterContadorEstrelas();
        System.out.println("Total: " + estrelasTotal + " estrelas.");

        entrada.close();
    }
}
