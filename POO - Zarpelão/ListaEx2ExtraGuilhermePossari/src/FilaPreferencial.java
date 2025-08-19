import java.util.ArrayList;

public class FilaPreferencial {
    ArrayList<Senha> filaPreferencial;
    public static int contador = 0;

    public FilaPreferencial() {
        filaPreferencial = new ArrayList<>();
    }

    public void addSenha(Senha senha){
        filaPreferencial.add(senha);
        System.out.println("Nova senha emitida " + senha.getSenha());
    }

    public void removerSenha(Senha senha){
        if(filaPreferencial.contains(senha)){
            filaPreferencial.remove(senha);
            System.out.println("Senha removida com sucesso!");
        }
        else {
            System.out.println("Senha nao esta na fila.");
        }
    }

    public void atenderUsuario(){
        if(filaPreferencial.size() == 0){
            System.out.println("Fila vazia");
            return;
        }
        Senha senhaPrimeiroUsuario = filaPreferencial.get(0);
        filaPreferencial.remove(senhaPrimeiroUsuario);
    }

    public int buscarFila (Senha senha){
        if(filaPreferencial.contains(senha)) {
            return filaPreferencial.indexOf(senha);
        }
        return -1;
    }

    public void imprimirFila(){
        System.out.println("Senhas na fila preferencial: " + filaPreferencial.size());
        for(Senha printar : filaPreferencial){
            System.out.println("Senha: " + printar.getSenha());
        }
    }

    public int tamanhoFilaPreferencial(){
        return filaPreferencial.size();
    }


}
