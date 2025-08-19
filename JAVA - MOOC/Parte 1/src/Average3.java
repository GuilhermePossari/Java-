import java.util.Scanner;

public class Average3 {
    public static void main(String [] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("Insira um número: ");
        int n1 = entrada.nextInt();

        System.out.println("Insira outro número: ");
        int n2 = entrada.nextInt();

        System.out.println("Insira um terceiro valor: ");
        int n3 = entrada.nextInt();

        double average = (n1 + n2 + n3) / 3.0;
        System.out.println("Média: " + average);

        entrada.close();
    }
}
