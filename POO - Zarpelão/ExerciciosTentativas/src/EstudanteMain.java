import java.util.Scanner;
import java.util.ArrayList;

public class EstudanteMain {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        GerenciadorEstudante lista = new GerenciadorEstudante();

        while(true){
        System.out.println("O que deseja?\n1 - Adicionar um estudante à lista.\n2- Remover estudante\n3 - Buscar um estudante\n4 - Printar a lista.\n5 - Encerrar processo");
        int opcao = entrada.nextInt();

        entrada.nextLine();
        switch(opcao){
            case 1:
                    System.out.println("Insira o nome do estudante");
                    String nome = entrada.nextLine();

                    System.out.println("Insira a matricula da estudante");
                    int matricula = entrada.nextInt();

                    Estudante estudante = new Estudante(nome, matricula);
                    lista.addEstudante(estudante);
                    break;

                case 2:
                    System.out.println("Informe a matricula do estudante que deseja remover: ");
                    int matriculaRemover = entrada.nextInt();
                    lista.removerEstudantePorMatricula(matriculaRemover);
                    break;

                case 3:
                    System.out.println("Insira a matricula do estudante que deseja buscar: ");
                    int matriculaBuscar = entrada.nextInt();
                    lista.buscarEstudanteMatricula(matriculaBuscar);
                    break;

                case 4: lista.listarEstudantes(estudantes); break;

                case 5: return;

            }
        }
    }
}
