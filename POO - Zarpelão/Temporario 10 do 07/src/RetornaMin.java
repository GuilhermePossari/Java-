import java.lang.Math;

public class RetornaMin {
    public static int min(double i, double j){
        return  Math.min( (int) i, (int) j);
    }

    public static void main(String[] args){
        double n1 = 4.5, n2 = 4.2;
        int minimo = min(n1, n2);
        System.out.println(minimo);
    }
}
