import java.util.Scanner;

public class NumberCount {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        int contador = 0;

        while(true){
            System.out.println("Insira um valor: ");
            int valor = entrada.nextInt();

            if(valor == 0){
                break;
            }
            contador++;
        }
        System.out.println(contador + " numeros foram inseridos antes de receber 0");

        entrada.close();
    }
}
