public class Ex2 {
    public static void main(String[] args){
        String nome = args[0];
        int vezes = Integer.parseInt(args[1]);
        for(int i = 0; i < vezes; i++){
            System.out.println(nome);
        }
    }
}
