import java.util.Scanner;

public class Multa {
    static void radar(int a){
        if(a > 120){
            System.out.println("MULTADO!");
        }
        else{
            System.out.println("Figas");
        }
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("Insira sua velocidade: ");
        int velocidade = entrada.nextInt();
        radar(velocidade);

        entrada.close();
    }
}
