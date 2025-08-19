import java.util.Scanner;

public class RBR {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);
        int sum = 0, numberCount = 0, evenNumber = 0, oddNumber = 0;

        while(true){
            System.out.println("Insira um valor: ");
            int valor = entrada.nextInt();

            if(valor == -1){
                break;
            }
            if(valor % 2 == 0){
                evenNumber++;
            }
            else if(valor % 2 != 0){
                oddNumber++;
            }
            sum += valor;
            numberCount++;
        }
        System.out.println("Thx! Bye!");
        System.out.println("Sum of elements: " + sum);
        System.out.println("Number of elements: " + numberCount);
        System.out.println("Average of elements: " + (sum / (double)numberCount));
        System.out.println("Odd numbers: " + oddNumber + "\nEven numbers: " + evenNumber);

        entrada.close();
    }
}
