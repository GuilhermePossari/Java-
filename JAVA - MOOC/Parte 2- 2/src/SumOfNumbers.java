import java.util.Scanner;

public class SumOfNumbers {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);
        int soma = 0;

        while(true){
            System.out.println("Insira um valor: ");
            int valor = entrada.nextInt();
            if(valor == 0){
                break;
            }
            soma += valor;
        }
        System.out.println(soma + " e o valor da soma.");

        entrada.close();
    }
}
