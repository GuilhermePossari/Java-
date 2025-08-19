/**
 * Exercício: Sistema de Controle de Senhas para Atendimento
 *
 * Este sistema controla a emissão de senhas para atendimento em uma repartição pública.
 * O sistema deve permitir as seguintes opções para manipulação da fila composta pelas senhas emitidas:
 *
 * 1. Emitir nova senha: o sistema deve emitir um valor inteiro aleatório para a senha e posicioná-lo no final da fila;
 * 2. Desistir da fila: o sistema deve permitir que o usuário remova da fila um usuário que desistiu de ser atendido;
 * 3. Atender usuário: o sistema deve permitir que o usuário portador da senha que está na frente da fila seja atendido. A senha deve ser removida da fila;
 * 4. Buscar posição na fila: o sistema deve permitir que o usuário informe o número da senha e receba como retorno a sua posição na fila;
 * 5. Imprimir fila: o sistema deve imprimir na tela os números de senha que estão aguardando na fila;
 * 6. Encerrar processo: termina a execução do programa.
 *
 * Abordagem:
 * - A classe `Senha` foi criada para representar uma senha com um valor inteiro.
 * - A classe `Fila` contém um ArrayList de objetos `Senha` e métodos para manipular a fila de senhas (adicionar, remover, atender, buscar e imprimir).
 * - A classe `Sistema` é a classe principal que contém um menu baseado em linhas de comando para permitir que o usuário interaja com o sistema.
 * - O método `equals` foi sobrescrito na classe `Senha` para permitir a comparação correta de objetos `Senha` com base no valor da senha.
 * - O método `hashCode` foi sobrescrito na classe `Senha` para manter o contrato com o método 'equals'.
 * - O método `toString` foi sobrescrito na classe `Senha` para fornecer uma representação legível da senha.
 */

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Scanner;

public class Sistema {
    public static void main(String[] args){
        SecureRandom aleatorio = new SecureRandom();
        Scanner entrada = new Scanner(System.in);

        System.out.println(FilaPreferencial.contador);

        ArrayList<Senha> filaFinal = new ArrayList<>();
        FilaPreferencial filaPreferencial = new FilaPreferencial();
        Fila fila = new Fila();
        int opcao;

        do {
            System.out.println("O que deseja executar na fila?");
            System.out.println("1- Emitir Senha para a fila comum\n2- Emitir senha para a fila preferencial\n3- Remover usuario");
            System.out.println("4- Atender usuario\n5- Buscar usuario\n6- Imprimir fila\n7- Encerrar processo");
            opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    int senha = aleatorio.nextInt(1000)+1;
                    Senha nova = new Senha(senha);
                    fila.addSenha(nova);
                    filaFinal.add(nova);
                    break;

                case 2:
                    int senhaPreferencial = aleatorio.nextInt(1000) + 1;
                    Senha novaPref = new Senha(senhaPreferencial);
                    filaPreferencial.addSenha(novaPref);
                    filaFinal.add(novaPref);
                    break;

                case 3:
                    System.out.println("Insira a senha do usuario que deseja remover: ");
                    int senhaRemover = entrada.nextInt();
                    Senha remover = new Senha(senhaRemover);
                    if(filaPreferencial.buscarFila(remover) != -1)
                        filaPreferencial.removerSenha(remover);
                    else if(fila.buscarFila(remover) != -1){
                        fila.removerFila(remover);
                    } else {
                        System.out.println("A senha inserida nao esta na fila");
                        break;
                    }
                    filaFinal.remove(remover);
                    break;

                case 4:
                    if(filaPreferencial.tamanhoFilaPreferencial() > 0 && FilaPreferencial.contador < 2) {
                        for (int i = 0; i < filaFinal.size(); i++) {
                            if (filaPreferencial.buscarFila(filaFinal.get(i)) != -1) {
                                filaPreferencial.atenderUsuario();
                                filaFinal.remove(i);
                                FilaPreferencial.contador++;
                                break;
                            }
                        }
                    }
                    else {
                        for (int i = 0; i < filaFinal.size(); i++) {
                            if (fila.buscarFila(filaFinal.get(i)) != -1) {
                                fila.atenderUsuario();
                                filaFinal.remove(i);
                                FilaPreferencial.contador = 0;
                                break;
                            }
                        }
                    }
                    System.out.println("Erro.");
                    break;

                case 5:
                    System.out.println("Insira a senha do usuario: ");
                    int senhaAtual = entrada.nextInt();
                    Senha atual = new Senha(senhaAtual);
                    int indiceSenha = fila.buscarFila(atual);
                    if(indiceSenha != -1) {
                        System.out.println("Senha esta na fila comum na posicao: " + (indiceSenha+1));
                    }
                    else if(filaPreferencial.buscarFila(atual) != -1){
                        indiceSenha = filaPreferencial.buscarFila(atual);
                        System.out.println("Senha esta na posicao " + (indiceSenha+1) + " da fila preferencial");
                    }
                    else {
                        System.out.println("A senha nao esta na fila");
                        break;
                    }
                    int indiceGeral = filaFinal.indexOf(atual);
                    System.out.println("Sua senha esta na posicao "+ (indiceGeral+1) + " da fila geral");
                    break;

                case 6:
                    System.out.println("Fila comum: ");
                    fila.imprimirFila();
                    System.out.println("Fila preferencial: ");
                    filaPreferencial.imprimirFila();
                    System.out.println("\nFila por ordem de pedido");
                    for(Senha percorrer : filaFinal){
                        if(filaPreferencial.buscarFila(percorrer) != -1){
                            System.out.println(percorrer.toString() + "*");
                        }
                        else {
                            System.out.println(percorrer.toString());
                        }
                    }
                    break;

                case 7:
                    System.out.println("Processo encerrado.");
                    break;
            }
        } while(opcao != 7);

        entrada.close();
    }
}
