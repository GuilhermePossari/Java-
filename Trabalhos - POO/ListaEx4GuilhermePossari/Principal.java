/*
 * Exercício: Sistema de Gerenciamento de Cursos com Notificações
 *
 * Este sistema simula o gerenciamento de cursos, permitindo realizar operações como adicionar cursos,
 * inscrever alunos e personalizar as notificações dos alunos cadastrados como observadores.
 *
 * O sistema oferece as seguintes funcionalidades principais:
 *
 * 1. Adicionar curso: o usuário pode cadastrar um novo curso, fornecendo o nome e a descrição do curso;
 * 2. Atualizar curso: permite atualizar a descrição de um curso existente, notificando automaticamente os alunos inscritos;
 * 3. Inscrever aluno: o sistema permite que um aluno seja inscrito como observador de um curso, recebendo notificações sobre atualizações;
 * 4. Personalizar notificação de aluno: permite ao usuário personalizar o tipo de notificação que um aluno inscrito recebe (com data, maiúsculas, ou marcado como urgente);
 * 5. Remover curso: o usuário pode remover um curso cadastrado, eliminando também os observadores associados.
 *
 * Abordagem:
 * - A interface `Observer` define o comportamento de atualização dos alunos quando há alterações nos cursos.
 * - A interface `Subject` é implementada pelos cursos, que podem registrar, remover e notificar os alunos inscritos.
 * - A classe `Aluno` implementa a interface `Observer`, recebendo notificações de acordo com o comportamento personalizado definido.
 * - Decoradores como `NotificacaoDecoratorData`, `NotificacaoDecoratorMaiusculo` e `NotificacaoDecoratorUrgente` personalizam as mensagens de notificação dos alunos.
 * - A classe `Principal` gerencia o menu de interação com o usuário, permitindo acessar todas as funcionalidades do sistema.
 *
 * O código foi desenvolvido utilizando o editor de texto Vim e rodado no terminal do Ubuntu.
 */


import java.util.Scanner;

public class Principal {
	public static void main(String[] args){
		Scanner entrada = new Scanner(System.in);
		Sistema sistema = new Sistema();
		int opcao;

		System.out.println("Insira o que deseja realizar: ");
	
		

		do{
			System.out.println("[1] Cadastrar novo curso\n[2] Atualizar informacao de um curso existente\n[3] Inscrever aluno em notificacao de um curso");
		        System.out.println("[4] Personalizar notificacoes de um aluno\n[5] Listar cursos cadastrados\n[6] Sair");	
			opcao = entrada.nextInt();
			entrada.nextLine();

			switch(opcao){
				case 1:
					sistema.addSubject();	
					break;
				case 2:
					sistema.atualizarCurso();
					break;
				case 3:
					sistema.attachObserver();
					break;
				case 4:
					sistema.personalizarNotificacaoDeAluno();
					break;
				case 5:
					sistema.printSubjects();
					break;
				case 6:
					System.out.println("Processo encerrado");
					break;
				default:
					System.out.println("Numero invalido");
					break;
			}
		
		} while(opcao != 6);

		entrada.close();
	}
}
