import java.util.Scanner;

public class GetFour {
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        while(true){
            System.out.println("Insira um valor: ");
            int n = entrada.nextInt();

            if(n == 4){
                break;
            }
        }

        entrada.close();
    }
}
