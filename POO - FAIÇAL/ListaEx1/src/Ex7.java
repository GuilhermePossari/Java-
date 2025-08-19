import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);
        System.out.println("Digite o valor inteiro: ");
        int valor = entrada.nextInt();
        int[] fibonacci = new int[valor + 1];

        fibonacci[0] = 1;
        fibonacci[1] = 1;

        for(int i = 2; i <= valor; i++){
            fibonacci[i] = fibonacci[i - 1] + fibonacci [i - 2];
        }

        if(valor == 1){
            System.out.println(fibonacci[0]);
        }
        else if(valor == 2){
            System.out.println(fibonacci[1]);
        }
        else {
            System.out.println(fibonacci[valor]);
        }

        entrada.close();
    }
}
