public class Estrela {
    private String nome, tipo;
    private int distancia;
    public static int contadorEstrelas = 0;

    public Estrela(String nome, String tipo, int distancia) {
        this.nome = nome;
        this.tipo = tipo;
        this.distancia = distancia;
        contadorEstrelas++;
    }

    public void exibirDetalhes(){
        System.out.println("Nome: " + nome + "\nTipo: " + tipo + "\nDistancia: " + distancia);
    }

    public static int obterContadorEstrelas(){
        return contadorEstrelas;
    }
}
