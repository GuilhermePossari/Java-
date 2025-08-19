import java.util.Scanner;

public class PositiveAverage {
    static double setMediaPositiva(){
        Scanner entrada = new Scanner(System.in);
        double soma = 0, countPositivo = 0;
        while (true) {
            System.out.println("Insira um valor: ");
            double valor = entrada.nextDouble();
            if(valor == 0){
                break;
            }
            else if(valor > 0) {
                soma += valor;
                countPositivo++;
            }
        }
        entrada.close();
        if(countPositivo == 0){
            System.out.println("Nenhum valor positivo inserido. Impossivel calcular media");
            return -1;
        }
        return soma / countPositivo;
    }

    public static void main(String[] args){
        double mediaPositiva = setMediaPositiva();
        if(mediaPositiva == -1){
            return;
        }
        System.out.println("A media dos valores inseridos eh " + mediaPositiva);
    }
}
