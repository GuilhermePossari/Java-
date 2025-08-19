import java.util.Scanner;

public class Modulo {

    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        System.out.println("Insira um numero: ");
        int num = entrada.nextInt();

        if(num < 0){
            System.out.println("O modulo do seu numero eh " + (num*-1));;
        }
        else {
            System.out.println("O modulo do seu numero eh " + num);
        }

        entrada.close();
    }
}
