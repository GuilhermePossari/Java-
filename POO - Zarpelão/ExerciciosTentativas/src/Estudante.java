public class Estudante {
    private String nome;
    private int matricula;

    public Estudante(String nome, int matricula){
        this.nome = nome;
        this.matricula = matricula;
    }

    public void getEstudante(){
        System.out.println("Estudante: " + nome + "\nMatricula: " + matricula);
    }
}
