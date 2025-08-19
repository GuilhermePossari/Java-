import java.util.Scanner;

public class SumOfArray {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);
        System.out.println("Insira qual o primeiro elemento do vetor: ");
        int numeroInicio = entrada.nextInt();

        System.out.println("Insira o elemento final do vetor: ");
        int numeroFinal = entrada.nextInt();
        int sum = 0;

        for(int i = numeroInicio; i <= numeroFinal; i++){
            sum += i;
        }
        System.out.println("A soma dos valores do vetor eh " + sum);

        entrada.close();
    }
}
