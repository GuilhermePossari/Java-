import java.util.Scanner;

public class Comparing {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        System.out.println("Insira dois valores: ");
        int n1 = entrada.nextInt();
        int n2 = entrada.nextInt();

        if (n1 > n2){
            System.out.println("O numero " + n1 + " eh maior que o numero " + n2);
        }
        else if(n1 < n2) {
            System.out.println("O numero " + n2 + " eh maior que o numero " + n1);
        }
        else {
            System.out.println("Os numeros sao iguais.");
        }

        entrada.close();
    }
}
