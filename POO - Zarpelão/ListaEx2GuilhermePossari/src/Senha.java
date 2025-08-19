import java.util.Objects;

public class Senha {
    private int senha;

    public Senha(int senha){
        this.senha = senha;
    }

    public int getSenha(){
        return this.senha;
    }

    @Override
    public String toString() {
        return "Senha: " + this.senha; //imprime o conteúdo de senha ao invés do método padrão toString da classe Object
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) return true; // Verifica se são o mesmo objeto
        if (objeto == null || getClass() != objeto.getClass()) return false; // Verifica se o objeto é da mesma classe
        Senha senha1 = (Senha) objeto; // Faz o cast para Senha
        return senha == senha1.senha; // Compara os campos relevantes
    }

    @Override
    public int hashCode() {
        return Objects.hash(senha); // Gera um hash code baseado no campo senha
    }
}
