import java.util.Scanner;

public class ForAprimorado {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        int[] valores = new int[10];
        int sum = 0;

        for(int number : valores) {
            System.out.println("Insira um valor: ");
            valores[number] = entrada.nextInt();
            sum += valores[number];
        }

        System.out.println("A soma dos valores eh " + sum);
        entrada.close();
    }
}
