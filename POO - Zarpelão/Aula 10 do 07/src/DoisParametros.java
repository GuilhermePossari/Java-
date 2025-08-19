import java.lang.Math;

public class DoisParametros {
    public static double calcularPotencia (double n1, double n2){
        return Math.pow(n1, n2);
    }

    public static void main(String[] args){
        double parametro1 = 2, parametro2 = 3;
        double potencia = calcularPotencia(parametro1, parametro2);

        System.out.println(potencia);
    }
}
