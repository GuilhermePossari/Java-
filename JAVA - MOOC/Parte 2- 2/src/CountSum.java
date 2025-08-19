import java.util.Scanner;

public class CountSum {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        int sum = 0, contadorNumeros = 0;

        while(true){
            System.out.println("Insira um valor: ");
            int valor = entrada.nextInt();
            if(valor == 0){
                break;
            }
            sum += valor;
            contadorNumeros++;
        }
        System.out.println("A soma dos " + contadorNumeros + " inseridos resulta em " + sum);

        entrada.close();
    }
}
