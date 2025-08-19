import java.util.Scanner;

public class Ancient {
    public static void main(String[] args){
        Scanner reg = new Scanner(System.in);

        System.out.println("Insira um ano: ");
        int ano = reg.nextInt();

        if(ano < 2015){
            System.out.println("Ancient History");
        }

        reg.close();
    }
}
