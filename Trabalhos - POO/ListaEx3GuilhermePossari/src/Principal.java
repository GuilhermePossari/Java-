/*
 * Exercício: Sistema de Gerenciamento de Frota de Veículos
 *
 * Este sistema simula a gestão de uma frota de veículos, permitindo realizar operações como adicionar,
 * mover, abastecer e realizar manutenção em diferentes tipos de veículos, como carros, caminhões e ônibus.
 *
 * O sistema oferece as seguintes funcionalidades principais:
 *
 * 1. Adicionar veículo: o usuário pode cadastrar um novo veículo na frota (Carro, Caminhão ou Ônibus);
 * 2. Mover veículo: permite mover um veículo selecionado, consumindo combustível com base na distância percorrida;
 * 3. Abastecer veículo: o sistema permite abastecer um veículo, com opção de completar o tanque ou adicionar uma quantidade específica;
 * 4. Manutenção: veículos que implementam a interface `Manutencao` podem passar por procedimentos de manutenção;
 * 5. Exibir frota: o sistema imprime os detalhes de todos os veículos cadastrados.
 *
 * Abordagem:
 * - A interface `Veiculo` define os métodos principais (mover, abastecer, mostrar detalhes) para os veículos.
 * - A classe `Carro`, `Caminhao` e `Onibus` implementam a interface `Veiculo`, fornecendo comportamento específico para cada tipo de veículo.
 * - A classe `Frota` contém um ArrayList de objetos `Veiculo` e métodos para gerenciar a frota.
 * - A classe `Principal` gerencia o menu de interação com o usuário, permitindo acessar todas as funcionalidades do sistema.
 *
 * O código foi desenvolvido utilizando o editor de texto Vim e rodado no terminal do Ubuntu.
 */

import java.util.Scanner;
import java.util.ArrayList;

public class Principal{
	public static void main(String[] args){
		Scanner leitor = new Scanner(System.in);
		Frota frota = new Frota();
		int opcao;

		do{
			System.out.println("Menu");
			System.out.println("[1] Cadastrar veiculo\n[2] Mover veiculo\n[3] Abastecer veiculo");
			System.out.println("[4] Realizar manutencao em um onibus\n[5] Mostrar detalhes da frota\n[6] Encerrar processo");
			opcao = leitor.nextInt();
			leitor.nextLine();

			switch(opcao){
				case 1:
					System.out.println("O que deseja cadastrar?\n[1] Carro\n[2] Caminhao\n[3] Onibus");
					int escolha = leitor.nextInt();
					leitor.nextLine();

					Veiculo veiculo = null;

					if(escolha == 1){
						veiculo = new Carro();
					}
					else if(escolha == 2){
						veiculo = new Caminhao();
					}
					else if(escolha == 3){
						veiculo = new Onibus();
					}
					else { 
						System.out.println("Opcao invalida."); 
						break;
					}

					veiculo.setVeiculo();
					frota.add(veiculo);
					break;

				case 2:
					System.out.println("Insira o indice do veiculo que deseja mover: ");
					int indice = leitor.nextInt();

					if(indice >= frota.tamanho()){
						System.out.println("Indice invalido.");
						break;
					}
					
					System.out.println("Insira a distancia que deseja percorrer: ");
					double distancia = leitor.nextDouble();
					
					frota.moverVeiculo(indice, distancia);
					break;
				case 3:
					System.out.println("Insira o indice do veiculo que deseja abastecer: ");
					int i = leitor.nextInt();

					if(i >= frota.tamanho()){
						System.out.println("Indice invalido.");
						break;
					}

					frota.abastecerVeiculo(i);
					break;
				case 4:
					frota.manutencaoVeiculo();
					break;
				case 5:
					frota.mostrarFrota();
					break;
					
				case 6:
					System.out.println("Processo encerrado");
					break;
				default:
					System.out.println("Opcao invalida.");
					break;
			}
		} while(opcao != 6);
		
		leitor.close();	
	}	
}
