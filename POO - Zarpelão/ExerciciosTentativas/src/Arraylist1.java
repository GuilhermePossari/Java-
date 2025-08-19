import java.util.Scanner;
import java.util.ArrayList;

public class Arraylist1 {
    public static void main(String[] args){
    ArrayList<Integer> lista = new ArrayList<Integer>();

    lista.add(10);
    lista.add(20);
    lista.add(30);

    for (Integer integer : lista) {
            System.out.println(integer);
    }
    }
}
