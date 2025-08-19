import java.util.ArrayList;
import java.util.Scanner;

public class Curso implements Subject{
	private String nome;
	private String descricao;
	protected ArrayList<Observer> listaInteressados = new ArrayList<>();
	
	/*public Curso(String nome, String descricao){
		this.nome = nome;
		this.descricao = descricao;
		listaInteressados = new ArrayList<>();
	}*/

	@Override
	public void setSubject(){
		Scanner entrada = new Scanner(System.in);
	
		System.out.println("Insira o nome do curso: ");
		this.nome = entrada.nextLine();

		System.out.println("Insira a descricao do curso: ");
		String novo = entrada.nextLine();
		setState(novo);
	}

	public String getState(){
		return descricao;
	}

	public void setState(String novaDescricao){
		this.descricao = novaDescricao;
		Notify();
	}

	@Override
	public void Attach(Observer obs){
		listaInteressados.add(obs);
		System.out.println("Interessado " + obs + " adicionado a lista"); 
	}

	@Override
	public void Detach(Observer obs){
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Insira o indice do observador que deseja retirar: ");
		int opcao = entrada.nextInt();
		entrada.nextLine();

		if(opcao > listaInteressados.size()){
			System.out.println("Indice invalido");
			return;
		}
	
		listaInteressados.remove(opcao);
		System.out.println("Interessado " + obs + " removido da lista");	
	}

	@Override
	public void Notify(){
		for(Observer atual : listaInteressados){
			atual.Update();	
		}
	}

	@Override
	public String toString(){
		return "Curso: " + nome + "\nDescricao: " + descricao;
	}
}
