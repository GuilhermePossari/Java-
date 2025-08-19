import java.util.Scanner;

public class Calculator {
    public static void calculate (int a, int b){
        System.out.println("Soma: " + (a+b) + "\nDiferença: " + (a-b) + "\nProduto: " + (a*b) + "\nQuantidade: " + (a*b) + "\nQuociente: " + ((double)a/b));;
    }

    public static void main(String[]args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("Insira dois números: ");
        int n1 = entrada.nextInt();
        int n2 = entrada.nextInt();

        calculate(n1,n2);

        entrada.close();
    }
}
