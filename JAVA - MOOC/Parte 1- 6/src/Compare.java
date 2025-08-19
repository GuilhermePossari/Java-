import java.util.Scanner;

public class Compare {
    public static void main(String[] args){
        Scanner rafa = new Scanner (System.in);

        System.out.println("Insira uma string: ");
        String str = rafa.nextLine();

        System.out.println("Insira outra string: ");
        String str2 = rafa.nextLine();

        if(str.equals(str2)){
            System.out.println("As strings são iguais.");
        }
        else {
            System.out.println("As strings sao diferentes");
        }

        rafa.close();
    }
}
