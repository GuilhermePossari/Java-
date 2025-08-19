public class SetGet {
    private int idade;
    private String nome;
    public static int contador = 0;

    public SetGet() {

    }

    public void setIdade(int idade){
        this.idade = idade;
    }

    public int getIdade(){
        return this.idade;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }
}
