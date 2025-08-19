import java.util.Scanner;
public class MainCarro {
    public static void main(String[] args) {
        Carro carro = new Carro();
        Scanner entrada = new Scanner(System.in);

        System.out.println("Insira a marca do carro: ");
        carro.marca = entrada.nextLine();

        System.out.println("Insira o modelo do carro: ");
        carro.modelo = entrada.nextLine();

        System.out.println("Qual a velocidade do carro: ");
        carro.velocidade = entrada.nextInt();

        carro.escolherMarcha();
    }
}
