import java.util.ArrayList;
import java.util.Scanner;

public class Sistema {
	private ArrayList<Subject> sistema;

	public Sistema(){
		sistema = new ArrayList<>();
	}

	public void addSubject(){
		Subject subject = new Curso();
		subject.setSubject();
		sistema.add(subject);
		System.out.println("Adicionado.");
	}

	public void atualizarCurso(){
		Scanner entrada = new Scanner(System.in);

		System.out.println("Insira o indice do curso que deseja atualizar: ");
		int i = entrada.nextInt();
		entrada.nextLine();

		if(i < 0 || i > sistema.size()){	
			System.out.println("Indice invalido");
			return;
		}

		(sistema.get(i)).setSubject();
		System.out.println("Curso atualizado");

		
	}
	
	public void personalizarNotificacaoDeAluno() {
        	Scanner entrada = new Scanner(System.in);

        	System.out.println("Insira o índice do curso onde o aluno está inscrito: ");
        	int c = entrada.nextInt();
        	entrada.nextLine();

        	if (c < 0 || c >= sistema.size()) {
            		System.out.println("Índice de curso inválido");
            		return;
        	}

        	Subject curso = sistema.get(c);
        	if (curso instanceof Curso) {
            		Curso cursoSelecionado = (Curso) curso;

            		System.out.println("Observadores inscritos: ");
            		for (int i = 0; i < cursoSelecionado.listaInteressados.size(); i++) {
                		System.out.println(i + " - " + cursoSelecionado.listaInteressados.get(i));
            		}

            		System.out.println("Selecione o índice do aluno para personalizar notificações: ");
            		int indiceAluno = entrada.nextInt();
            		entrada.nextLine();

            		if (indiceAluno < 0 || indiceAluno >= cursoSelecionado.listaInteressados.size()) {
                		System.out.println("Índice de aluno inválido");
                		return;
            		}

            		Observer aluno = cursoSelecionado.listaInteressados.get(indiceAluno);

            		if (aluno instanceof Aluno) {
                		Aluno alunoSelecionado = (Aluno) aluno;
                
                		Notificacao novaNotificacao = personalizarNotificacao();
                		alunoSelecionado.setNotificacao(novaNotificacao);

                		System.out.println("Notificação do aluno " + alunoSelecionado.getNome() + " foi personalizada.");
            		}
        	} else {
            		System.out.println("Nenhum aluno inscrito no curso selecionado.");
        	}
    	}

    	public Notificacao personalizarNotificacao() {
        	Notificacao notificacao = new NotificacaoBasica(); 

        	Scanner entrada = new Scanner(System.in);
        	System.out.println("Deseja adicionar personalizações à notificação?");
        	System.out.println("1 - Adicionar Data");
        	System.out.println("2 - Colocar em Maiúsculas");
        	System.out.println("3 - Marcar como Urgente");
        	System.out.println("4 - Não adicionar mais nada");
        
        	boolean continuar = true;
        	while (continuar) {
            		System.out.println("Escolha uma opção: ");
            		int opcao = entrada.nextInt();
            		entrada.nextLine();

            		switch (opcao) {
                		case 1:
                		    	notificacao = new NotificacaoDecoratorData(notificacao);
                    			System.out.println("Notificação personalizada com Data.");
                    			break;
                		case 2:
                    			notificacao = new NotificacaoDecoratorMaiusculo(notificacao);
                    			System.out.println("Notificação personalizada em Maiúsculas.");
                    			break;
                		case 3:
                    			notificacao = new NotificacaoDecoratorUrgente(notificacao);
                    			System.out.println("Notificação marcada como Urgente.");
                    			break;
                		case 4:
                    			continuar = false; 
                    			break;
                		default:
                    			System.out.println("Opção inválida.");
            		}
        	}

        	return notificacao;
    	}

    	public void attachObserver() {
        	Scanner entrada = new Scanner(System.in);

        	System.out.println("Insira o indice do curso em que deseja se inscrever: ");
        	int c = entrada.nextInt();
        	entrada.nextLine();

        	if (c < 0 || c >= sistema.size()) {
            	System.out.println("Indice invalido");
            	return;
        	}

        	System.out.println("Insira o nome do aluno: ");
        	String nome = entrada.nextLine();

       
      		Notificacao notificacaoPersonalizada = personalizarNotificacao();

       
        	Observer aluno = new Aluno(nome, notificacaoPersonalizada);  

        	(sistema.get(c)).Attach(aluno);
        	System.out.println("Usuario inscrito com notificações personalizadas.");
    	}	

	public void removeSubject(){
		Scanner entrada = new Scanner(System.in);

		System.out.println("Insira o indice do elemento que deseja remover: ");
		int indice = entrada.nextInt();

		if(indice > sistema.size() || indice < 0){
			System.out.println("Indice invalido");
			return;
		}

		sistema.remove(sistema.get(indice));
		System.out.println("Elemento removido");
	}

	public void printSubjects(){
		for(Subject atual : sistema){
			System.out.println(atual);
		}
	}
}
