package edu;

public class Tabuleiro {
    private Carta[][] cartas;
    private Jogador[][] donos;

    public Tabuleiro() {
        cartas = new Carta[3][3];
        donos = new Jogador[3][3];
    }

    public boolean posicaoLivre(int linha, int coluna) {
        if (linha < 0 || linha >= 3
                || coluna < 0 || coluna >= 3) {
            return false;
        }

        if (cartas[linha][coluna] == null) {
            return true;
        } else {
            return false;
        }
    }

    public void colocarCarta(
            int linha, int coluna, Carta carta, Jogador jogador) {

        if (posicaoLivre(linha, coluna) == false) {
            throw new IllegalArgumentException(
                "Posicao invalida ou ocupada."
            );
        }

        cartas[linha][coluna] = carta;
        donos[linha][coluna] = jogador;
    }

    public Carta getCarta(int linha, int coluna) {
        return cartas[linha][coluna];
    }

    public Jogador getDono(int linha, int coluna) {
        return donos[linha][coluna];
    }

    public void alterarDono(int linha, int coluna, Jogador novoDono) {
        donos[linha][coluna] = novoDono;
    }

    public int contarCartasDoJogador(Jogador jogador) {
        int total = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (donos[i][j] == jogador) {
                    total++;
                }
            }
        }

        return total;
    }
}
