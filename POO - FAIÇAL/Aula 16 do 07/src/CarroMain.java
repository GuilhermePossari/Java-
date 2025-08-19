import java.util.Scanner;

public class CarroMain {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        System.out.println("Quantos carros deseja inserir: ");
        int numeroCarros = entrada.nextInt();

        Carro[] carro = new Carro[numeroCarros];

        for(int i = 0; i < numeroCarros; i++){
            entrada.nextLine();
            System.out.println("Insira o nome do carro: ");
            String nome = entrada.nextLine();

            System.out.println("Insira a marca do carro: ");
            String marca = entrada.nextLine();

            System.out.println("Insira a velocidade do carro: ");
            double velocidade = entrada.nextInt();

            carro[i] = new Carro(nome, marca);
            carro[i].escolherMarcha(velocidade);
        }

        entrada.close();
    }
}
