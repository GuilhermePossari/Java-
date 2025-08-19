public class Estrela {
    public String nome;
    public String tipo;
    double distância;
    private static int contadorEstrelas = 0;

    public void setEstrela(String nome, String tipo, double distancia){
        this.nome = nome;
        this.tipo = tipo;
        this.distância = distancia;
        contadorEstrelas++;
    }

    public void exibirDetalhes(){
        System.out.println("Nome da estrela: " + this.nome);
        System.out.println("Tipo da estrela: " + this.tipo);
        System.out.println("Distancia: " + this.distância);
    }

    public static int obterContadorEstrelas (){
        System.out.println("Número de estrelas: " + contadorEstrelas);
        return contadorEstrelas;
    }
}
