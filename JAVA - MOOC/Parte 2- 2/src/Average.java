import java.util.Scanner;

public class Average{
    static int setMedia(){
        Scanner entrada = new Scanner(System.in);
        int contadorNumeros = 0, soma = 0;

        while(true){
            System.out.println("Insira um valor: ");
            int valor = entrada.nextInt();
            if(valor == 0){
                break;
            }
            soma += valor;
            contadorNumeros++;
        }
        entrada.close();
        return soma/contadorNumeros;

    }

    public static void main(String[] args){
        int media = setMedia();
        System.out.println("A media dos numeros passados eh: " + media);
    }
}
