import java.util.ArrayList;

public class GerenciadorEstudante {
    private ArrayList<Estudante> lista;

    public GerenciadorEstudante() {
        lista = new ArrayList<Estudante>();
    }

    public void addEstudante(Estudante est){
        lista.add(est);
    }

    public void removerEstudantePorMatricula(int matricula){
        Estudante est = lista.remove(estudante);
    }

    public void buscarEstudanteMatricula(int matricula){
        if(lista.contains(matricula)){
            System.out.println("Estudante encontrado");
            System.out.println(lista.get(lista.indexOf(matricula)));
        }
        else {
            System.out.println("Estudante nao encontrado");
        }
    }

    public void listarEstudantes(ArrayList<Estudante> lista){
        for (Estudante estudante : lista) {
            System.out.println(estudante);
        }
    }

}
