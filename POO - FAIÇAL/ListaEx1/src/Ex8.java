import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Insira seu peso, em quilos: ");
        double peso = entrada.nextDouble();

        System.out.println("Insira sua altura, em metros: ");
        double altura = entrada.nextDouble();

        double IMC = peso/(altura*altura);

        System.out.println("Seu IMC é: " + IMC);
        entrada.close();
    }
}
