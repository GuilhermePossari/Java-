import java.util.Scanner;

public class StartEnd {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("Deseja partir de qual numero?");
        int inicio = entrada.nextInt();

        System.out.println("Deseja chegar ate qual numero?");
        int chegada = entrada.nextInt();

        if(inicio > chegada){
            System.out.println("Impossivel.");
            return;
        }

        for(int i = inicio; i <= chegada; i++){
            System.out.println(i);
        }

        entrada.close();
    }
}
