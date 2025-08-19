import java.util.Scanner;

public class ParOuImpar {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);
        System.out.println("Insira um numero:");
        int num = entrada.nextInt();

        System.out.println(num % 2 == 0 ? "Par" : "Impar");

        entrada.close();
    }
}
