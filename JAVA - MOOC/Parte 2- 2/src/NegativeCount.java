import java.util.Scanner;

public class NegativeCount{
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);
        int contadorNeg = 0;

        while (true){
            System.out.println("Insira um valor: ");
            int valor = entrada.nextInt();

            if(valor < 0){
                contadorNeg++;
            }
            else if(valor == 0){
                break;
            }
        }
        System.out.println(contadorNeg + " valores negativos foram inseridos antes da leitura de 0");

        entrada.close();
    }
}
