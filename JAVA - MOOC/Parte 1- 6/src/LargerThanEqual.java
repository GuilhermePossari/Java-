import java.util.Scanner;

public class LargerThanEqual {
    public static  void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        System.out.println("Insira dois numeros inteiros: ");
        int n1 = entrada.nextInt();
        int n2 = entrada.nextInt();

        if(n1 > n2){
            System.out.println(n1);
        }
        else if(n1 < n2){
            System.out.println(n2);
        }
        else {
            System.out.println("Os números são iguais");
        }

        entrada.close();
    }
}
