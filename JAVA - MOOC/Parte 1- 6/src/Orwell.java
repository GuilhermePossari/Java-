import java.util.Scanner;

public class Orwell {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("Insira um número: ");
        int numero = entrada.nextInt();

        if(numero == 1984){
            System.out.println("Orwell!");
        }
        else {
            System.out.println("Affers");
        }

        entrada.close();
    }
}
