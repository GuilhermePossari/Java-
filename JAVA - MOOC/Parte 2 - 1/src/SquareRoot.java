import java.util.Scanner;

public class SquareRoot {
    static double raizQuadrada (double a){
        return Math.sqrt(a);
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);
        System.out.println("Insira um valor: ");
        double valor = entrada.nextDouble();

        double raiz = raizQuadrada(valor);

        System.out.println("A raiz quadrada do seu valor eh " + raiz);

        entrada.close();
    }
}
