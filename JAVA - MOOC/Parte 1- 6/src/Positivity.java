import java.util.Scanner;

public class Positivity {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        System.out.println("Digite um valor: ");
        int valor = entrada.nextInt();

        if(valor < 0){
            System.out.println("Negativo");
        }
        else {
            System.out.println("Positivo");
        }

        entrada.close();
    }
}
