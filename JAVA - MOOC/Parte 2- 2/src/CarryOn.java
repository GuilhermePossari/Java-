import java.util.Scanner;

public class CarryOn {
    public static void main(String[] args){
        Scanner entrada  = new Scanner (System.in);

        while(true){
            System.out.println("Devemos continuar?");
            String resposta = entrada.nextLine();

            if(resposta.equals("no") || resposta.equals("nao")){
                break;
            }
        }
        System.out.println("Programa encerrado");

        entrada.close();
    }
}
