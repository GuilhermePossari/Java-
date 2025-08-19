/*
 * Exercício: Imprimir triângulos
 *
 * Este programa solicita ao usuário o número de triângulos a serem impressos e, em seguida,
 * para cada triângulo, solicita o número de níveis. O programa imprime os triângulos usando
 * asteriscos (*), garantindo que cada triângulo tenha pelo menos dois níveis.
 *
 * Requisitos:
 * - O usuário deve inserir um número positivo de triângulos.
 * - Cada triângulo deve ter pelo menos dois níveis.
 *
 * Autor: Guilherme Possari
 * Data: 03/07/2024
 */

import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args){           //início do procedimento
        Scanner entrada = new Scanner (System.in);

        System.out.println("Insira o numero de triangulos que deseja imprimir: ");     //recebe o número de triângulos do teclado
        int numTriangulos = entrada.nextInt();
        if (numTriangulos <= 0) {                                                             // verificação que é um número válido(natural)
            System.out.println("Numero invalido.\n");
            return;                                                                    //encerra o programa caso falhe a verificação
        }
        int[] nivelTriangulos = new int[numTriangulos];                                              //criação do vetor nívelTri para armazenar o nível de cada triângulo

        for(int count = 0; count < numTriangulos; count++){                                          //loop para receber o nível de cada triângulo do teclado
            System.out.printf("Insira quantos niveis deseja no triangulo %d: ", count+1);
            nivelTriangulos[count] = entrada.nextInt();
            if(nivelTriangulos[count] <= 1){                                                         //verificação que garante que o triângulo a ser printado seja realmente um triângulo
                System.out.println("Invalido. Insira um valor que configure um triangulo.\n");
                return;                                                                        //encerra o programa caso falhe a verificação
            }
        }

        for(int i = 0; i < numTriangulos; i++){                               //loop que garante a impressão do número de triângulos lidos do teclado
            for(int j = 0; j < nivelTriangulos[i]; j++){                      //loop que inicia a impressão de cada triângulo, responsável pela quebra de linha
                for(int k = 0; k <= j; k++){                           //loop que printa o "*"
                    System.out.print("*");
                }
                System.out.print("\n");
            }
        }
        entrada.close();                                               //libera a memória alocada para o Scanner
    }
}
