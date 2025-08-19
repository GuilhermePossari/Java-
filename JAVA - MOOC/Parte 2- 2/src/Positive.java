import java.util.Scanner;

public class Positive {
    static int getSquared (int a){
        return a*a;
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        while(true) {
            System.out.println("Insira um valor positivo: ");
            int valor = entrada.nextInt();

            if(valor > 0){
                int quadrado = getSquared(valor);
                System.out.println(quadrado);
            }
            else if(valor == 0){
                break;
            }
            else {
                System.out.println("Invalido. Tente novamente.");
                continue;
            }
        }

        entrada.close();
    }
}
