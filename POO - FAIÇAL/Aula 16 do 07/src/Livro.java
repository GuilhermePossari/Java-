public class Livro {
    private String titulo, autor;
    private int anoPubli, qtdePags;

    public Livro (String titulo, String autor, int anoPubli, int qtdePags){
        this.titulo = titulo;
        this.autor = autor;
        this.anoPubli = anoPubli;
        this.qtdePags = qtdePags;
    }

    public void exibirLivro(){
        System.out.printf("\nTitulo: " + this.titulo + "\nAutor: " + this.autor + "\nPublicado em: " + this.anoPubli + "\nQuantidade: " + this.qtdePags);
    }
}