import java.util.Scanner;

public class Factorial{
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        System.out.println("Insira um valor: ");
        int valor = entrada.nextInt();
        int fatorial = valor;
        for(int i = 1; i < valor; i++){
            fatorial *=  i;
        }
        System.out.println("O fatorial do seu numero eh " + fatorial);

        entrada.close();
    }
}
