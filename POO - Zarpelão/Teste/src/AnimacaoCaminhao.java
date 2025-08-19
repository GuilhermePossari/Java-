public class AnimacaoCaminhao {

    public static void main(String[] args) {
        // Dimensões da tela virtual
        int larguraTela = 100;
        int alturaTela = 12;

        // Matriz para representar a tela
        char[][] tela = new char[alturaTela][larguraTela];

        // Preencher a estrada estática (estrada superior, meio e inferior)
        for (int x = 0; x < larguraTela; x++) {
            tela[5][x] = '-';  // Linha do meio parada (estrada)
            tela[4][x] = ' ';   // Espaço entre a linha do meio e a faixa contínua
            tela[6][x] = ' ';   // Espaço entre a faixa contínua e a linha do meio
            tela[7][x] = '=';  // Estrada superior
            tela[8][x] = '=';  // Estrada inferior
            // Preencher o "céu" com espaços (linhas acima da estrada)
            for (int y = 0; y < 4; y++) {
                tela[y][x] = ' ';
            }
            // Preencher o "chão" com espaços (linhas abaixo da estrada)
            for (int y = 9; y < alturaTela; y++) {
                tela[y][x] = ' ';
            }
        }

        // Design do caminhão (dividido em linhas para a matriz)
        String[] caminhao = {
                " ______________________    _ ",
                "|                      |  _|____",
                "|                      | |  [__]|",
                "|                      | |      |",
                "|______________________|_|______|",
                " (_)(_)                   (_)(_) "
        };

        int larguraCaminhao = caminhao[0].length(); // Largura do caminhão
        int posicaoInicialY = 0; // Posição vertical onde o caminhão começa

        // Loop para mover o caminhão da esquerda para a direita
        for (int posicao = 0; posicao < larguraTela + larguraCaminhao; posicao++) {
            // Usar sequência ANSI para mover o cursor para o início (no topo)
            System.out.print("\033[H");

            // Limpar a parte do caminhão da matriz antes de restaurar a estrada
            for (int y = 0; y < caminhao.length; y++) {
                for (int x = 0; x < larguraTela; x++) {
                    // Limpar a área do caminhão
                    if (y + posicaoInicialY < alturaTela) {
                        tela[y + posicaoInicialY][x] = ' ';
                    }
                }
            }

            // Inserir o caminhão na posição correta
            for (int y = 0; y < caminhao.length; y++) {
                for (int x = 0; x < caminhao[y].length(); x++) {
                    int posX = posicao - larguraCaminhao + x;
                    if (posX >= 0 && posX < larguraTela) {
                        tela[posicaoInicialY + y][posX] = caminhao[y].charAt(x);
                    }
                }
            }

            // Inserir as rodas (apenas parte inferior do caminhão) antes de restaurar a estrada
            for (int x = 0; x < larguraCaminhao; x++) {
                int posX = posicao - larguraCaminhao + x;
                if (posX >= 0 && posX < larguraTela) {
                    // As rodas estão na última linha do caminhão
                    tela[5 + caminhao.length - 1][posX] = caminhao[caminhao.length - 1].charAt(x);
                }
            }

            // Restaurar a estrada após o caminhão passar
            for (int x = 0; x < larguraTela; x++) {
                tela[7][x] = '='; // Estrada superior
                tela[5][x] = '-'; // Linha do meio
                tela[8][x] = '='; // Estrada inferior
            }

            // Exibir a matriz
            for (int y = 0; y < alturaTela; y++) {
                for (int x = 0; x < larguraTela; x++) {
                    System.out.print(tela[y][x]);
                }
                System.out.println(); // Nova linha após cada linha da matriz
            }

            try {
                Thread.sleep(200); // Tempo de espera entre os "frames"
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Caminhão saiu da tela!");
    }
}
