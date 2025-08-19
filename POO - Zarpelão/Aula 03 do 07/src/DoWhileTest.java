public class DoWhileTest {
    public static void main(String[] args){
        int counter = 1;

        do {
            System.out.println(counter);
            counter++;
        }
        while(counter < 10);
        System.out.println("Valor chegou a 10");
    }
}
