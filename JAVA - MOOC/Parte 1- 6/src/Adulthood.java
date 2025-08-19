import java.util.Scanner;

public class Adulthood {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        System.out.println("Insira sua idade: ");
        int idade = entrada.nextInt();

        if(idade >= 18){
            System.out.println("Adulto");
        }
        else {
            System.out.println("Menor de idade");
        }
        entrada.close();
    }
}
