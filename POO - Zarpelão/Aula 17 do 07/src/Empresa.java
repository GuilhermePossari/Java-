import java.security.SecureRandom;

public class Empresa {
    public static void main(String[] args){
        SecureRandom aleatorio = new SecureRandom();
        int[] faixa = new int[7];
        int[] vendas = new int[50];

        for(int i = 0; i < vendas.length; i++){
            vendas[i] = aleatorio.nextInt(700) + 1;
            if(vendas[i] >=1 && vendas[i] < 100){
                faixa[0] += 1;
            }
            else if(vendas[i] >=100 && vendas[i] < 200){
                faixa[1] += 1;
            }
            else if(vendas[i] >=200 && vendas[i] < 300){
                faixa[2] += 1;
            }
            else if(vendas[i] >=300 && vendas[i] < 400){
                faixa[3] += 1;
            }
            else if(vendas[i] >=400 && vendas[i] < 500){
                faixa[4] += 1;
            }
            else if(vendas[i] >=500 && vendas[i] < 600){
                faixa[5] += 1;
            }
            else if(vendas[i] >=600 && vendas[i] < 700){
                faixa[6] += 1;
            }
        }

        for(int i = 0; i < faixa.length; i++){
            System.out.println("Faixa " + (i+1) +": " + faixa[i]);
        }

    }
}
