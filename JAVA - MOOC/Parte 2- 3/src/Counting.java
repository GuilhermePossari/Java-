import java.util.Scanner;

public class Counting {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        System.out.println("Deseja contar até que número?");
        int contagem = entrada.nextInt();

        for(int i = 1; i <= contagem; i++){
            System.out.println(i);
        }

        entrada.close();
    }
}
