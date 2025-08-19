import java.util.Scanner;

public class RectangleMain {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        Rectangle r = new Rectangle();

        System.out.printf("Valores de area e perimetro iniciais do retangulo: \nComprimento: %f\nProfundidade: %f\n\n", r.get_length(), r.get_width());

        System.out.printf("Insira novos valores de comprimento e profundidade para o retangulo: ");

        r.set_length(input.nextFloat());
        r.set_width(input.nextFloat());

        System.out.printf("Novos valores: \nComprimento: %f\nProfundidade: %f\n\n", r.get_length(), r.get_width());

        System.out.printf("Perimetro do retangulo: %f\nArea: %f\n\n", r.perimetro(), r.area());

        input.close();
    }

}
