import java.util.Scanner;

public class DiasEmSegundos {
    public static int setSegundos(int dias){
        return dias * 86400;
    }
    public static void main(String[] args){
        Scanner entrada = new Scanner (System.in);

        System.out.println("Insira o numero de dias: ");
        int dias = entrada.nextInt();

        int segundos = setSegundos(dias);
        System.out.println(dias + " dias equivalem a " + segundos + " segundos");

        entrada.close();
    }
}
