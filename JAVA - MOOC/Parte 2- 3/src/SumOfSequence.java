import java.util.Scanner;

public class SumOfSequence {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        System.out.println("Insira o ultimo numero da soma: ");
        int numFinal = entrada.nextInt();
        int sum = 0;

        System.out.print("A soma final ");
        for(int i = 1; i <= numFinal; i++){
            sum += i;

            if(i < numFinal) {
                System.out.print(" + " + sum);
            }
        }
        System.out.print(" eh " + sum);
        entrada.close();
    }
}
