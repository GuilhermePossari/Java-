import java.util.Scanner;

public class CountingHundred {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int num;
        while (true) {
            System.out.println("Deseja contar ate 100 a partir de que numero?");
            num = entrada.nextInt();
            if (num > 100) {
                System.out.println("O numero deve ser menor que 100");
            } else {
                break;
            }
        }

        for (int i = num; i <= 100; i++) {
            System.out.println(i);
        }
        entrada.close();
    }
}
