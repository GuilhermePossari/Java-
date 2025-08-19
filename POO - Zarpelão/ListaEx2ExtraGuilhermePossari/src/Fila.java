import java.util.ArrayList;

public class Fila {
    private ArrayList<Senha> fila;

    public Fila() {
        fila = new ArrayList<>();
    }
    public void addSenha(Senha senha){
        fila.add(senha);
        System.out.println("Nova senha emitida: " + senha.getSenha());
    }

    public void removerFila(Senha senha){
        if(fila.contains(senha)){
            fila.remove(senha);
            System.out.println("Senha removida com sucesso!");
        }
        else {
            System.out.println("Senha inserida nao esta na fila");
        }
    }

    public void atenderUsuario(){
        if(fila.size() == 0){
            System.out.println("Fila vazia");
            return;
        }
        Senha senhaRemovida = fila.get(0);
        fila.remove(senhaRemovida);
        System.out.println("Usuario atendido!");
    }

    public int buscarFila(Senha senha){
        if(fila.contains(senha)) {
            return fila.indexOf(senha);
        }
        return -1;
    }

    public void imprimirFila(){
        System.out.println("Numero de elementos na fila: " + fila.size());
        for (int i = 0; i < fila.size(); i++) {
            System.out.println(fila.get(i) + " ");
        }
        System.out.println();
    }
}

