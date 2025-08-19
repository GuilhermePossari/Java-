import java.util.Scanner;

public class RectangleMain {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        Rectangle retangulo = new Rectangle();

        System.out.println("Insira o comprimento do retangulo: ");
        double comprimento = entrada.nextDouble();
        retangulo.setLength(comprimento);

        System.out.println("Insira a largura do retangulo: ");
        double largura = entrada.nextDouble();
        retangulo.setWidth(largura);

        System.out.println("Comprimento do retangulo: " + retangulo.getLength());
        System.out.println("Largura do retangulo: " + retangulo.getWidth());
        System.out.println("Area do retangulo: " + retangulo.setArea(comprimento, largura));
        System.out.println("Perimetro do retangulo: " + retangulo.setPerimetro(comprimento, largura));

        entrada.close();
    }
}
