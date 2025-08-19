import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite quantos níveis deseja ter em seu triângulo: ");
        int niveis = entrada.nextInt();

        for(int i = 0; i < niveis; i++){
            for(int j = 0; j <= i; j++){
                System.out.print("*");
            }
            System.out.print("\n");
        }
        entrada.close();
    }
}
