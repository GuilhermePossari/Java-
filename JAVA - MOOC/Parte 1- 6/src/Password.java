import java.util.Scanner;

public class Password {
    public static void main(String[] args){
        Scanner leitor = new Scanner (System.in);

        System.out.println("Insira a senha: ");
        String senha = leitor.nextLine();

        if(senha.equals("Caput Draconis")){
            System.out.println("Bem vindo!");
        }
        else {
            System.out.println("Rala");
        }

        leitor.close();
    }
}
