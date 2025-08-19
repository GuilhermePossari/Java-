import java.security.SecureRandom;

public class EmpresaResolucaoEficiente {
    public static void main(String[] args){
        SecureRandom aleatorio = new SecureRandom();
        int[] faixa = new int[7];
        int[] vendas = new int[50];

        for(int i = 0; i < vendas.length; i++){
            vendas[i] = aleatorio.nextInt(700) + 1;

            int indice = vendas[i] / 100;
            faixa[indice]++;
        }
        for(int i = 0; i < faixa.length; i++){
            System.out.println("Faixa " + (i+1) +": " + faixa[i]);
        }
    }
}