public class Produto {

    public static int Product (int... a){
        int produto = 1;
        /*for(int i = 0; i < a.length; i++){
            produto *= a[i];
        }*/

        for(int valor: a){
            produto *= valor;
        }
        return produto;
    }

    public static void main(String[] args){

        int[] a = {1,2,3,4,5};
        int produtoFinal = Product(a);
        System.out.println(Product(4, 8, 10));

        System.out.println(produtoFinal);
    }
}
