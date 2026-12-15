package edu;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Jogo {

    private Jogador jogador1;
    private Jogador jogador2;
    private Tabuleiro tabuleiro;
    private Jogador jogadorAtual;
    private Baralho baralho;
    private Random random;
    private int jogadas;
    private Carta cartaRecebidaJogador1;
    private Carta cartaRecebidaJogador2;
    private List<String> ultimasCapturas;

    public Jogo() {

        jogador1 = new Jogador("Jogador 1");
        jogador2 = new Jogador("Jogador 2");

        tabuleiro = new Tabuleiro();
        baralho = new Baralho();
        random = new Random();

        jogadas = 0;

        ultimasCapturas = new ArrayList<String>();

        distribuirCartas();
        aplicarSwap();

        jogadorAtual = jogador1;
    }

    private void distribuirCartas() {

        for (int i = 0; i < 5; i++) {

            jogador1.adicionarCarta(baralho.comprarCarta());
            jogador2.adicionarCarta(baralho.comprarCarta());
        }
    }

    private void aplicarSwap() {

        int indice1 = random.nextInt(jogador1.getMao().size());
        int indice2 = random.nextInt(jogador2.getMao().size());

        Carta carta1 = jogador1.getMao().get(indice1);
        Carta carta2 = jogador2.getMao().get(indice2);

        cartaRecebidaJogador1 = carta2;
        cartaRecebidaJogador2 = carta1;

        jogador1.substituirCarta(indice1, carta2);
        jogador2.substituirCarta(indice2, carta1);
    }

    public void jogarCarta(int linha, int coluna, int indiceCarta) {

        if (jogadas >= 9) {
            throw new IllegalStateException("A partida terminou.");
        }

        if (tabuleiro.posicaoLivre(linha, coluna) == false) {
            throw new IllegalArgumentException("Posicao ocupada.");
        }

        if (indiceCarta < 0
                || indiceCarta >= jogadorAtual.getMao().size()) {

            throw new IllegalArgumentException("Carta invalida.");
        }

        ultimasCapturas.clear();

        Carta carta = jogadorAtual.jogarCarta(indiceCarta);

        tabuleiro.colocarCarta(
            linha, coluna, carta, jogadorAtual
        );

        capturarVizinhos(linha, coluna, jogadorAtual, carta);

        jogadas++;

        if (jogadas % 2 == 0) {
            jogadorAtual = jogador1;
        } else {
            jogadorAtual = jogador2;
        }
    }

    private void capturarVizinhos(
            int linha, int coluna, Jogador atual, Carta carta) {

        int iguais = 0;

        if (ehIgual(linha - 1, coluna, atual,
                carta.getCima(), 1)) {
            iguais++;
        }

        if (ehIgual(linha + 1, coluna, atual,
                carta.getBaixo(), 0)) {
            iguais++;
        }

        if (ehIgual(linha, coluna - 1, atual,
                carta.getEsquerda(), 3)) {
            iguais++;
        }

        if (ehIgual(linha, coluna + 1, atual,
                carta.getDireita(), 2)) {
            iguais++;
        }

        verificarCaptura(
            linha - 1, coluna, atual, carta.getCima(), 1, iguais
        );

        verificarCaptura(
            linha + 1, coluna, atual, carta.getBaixo(), 0, iguais
        );

        verificarCaptura(
            linha, coluna - 1, atual, carta.getEsquerda(), 3, iguais
        );

        verificarCaptura(
            linha, coluna + 1, atual, carta.getDireita(), 2, iguais
        );
    }

    private boolean ehIgual(
            int linha, int coluna, Jogador atual,
            int valorNovo, int ladoVizinho) {

        if (linha >= 0 && linha < 3
                && coluna >= 0 && coluna < 3) {

            Carta vizinha = tabuleiro.getCarta(linha, coluna);
            Jogador dono = tabuleiro.getDono(linha, coluna);

            if (vizinha != null && dono != null && dono != atual) {

                int valorVizinho = obterValor(vizinha, ladoVizinho);

                if (valorNovo == valorVizinho) {
                    return true;
                }
            }
        }

        return false;
    }

    private void verificarCaptura(
            int linha, int coluna, Jogador atual,
            int valorNovo, int ladoVizinho, int iguais) {

        if (linha >= 0 && linha < 3
                && coluna >= 0 && coluna < 3) {

            Carta vizinha = tabuleiro.getCarta(linha, coluna);
            Jogador dono = tabuleiro.getDono(linha, coluna);

            if (vizinha != null && dono != null && dono != atual) {

                int valorVizinho = obterValor(vizinha, ladoVizinho);

                boolean maior = valorNovo > valorVizinho;
                boolean mesmaBorda = valorNovo == valorVizinho;

                if (maior || (iguais >= 2 && mesmaBorda)) {

                    ultimasCapturas.add(
                        "Carta " + vizinha.getNome()
                        + " capturada por " + atual.getNome() + "!"
                    );

                    tabuleiro.alterarDono(linha, coluna, atual);

                    atual.ganharPonto();
                    dono.perderPonto();
                }
            }
        }
    }

    private int obterValor(Carta carta, int lado) {

        if (lado == 0) {
            return carta.getCima();

        } else if (lado == 1) {
            return carta.getBaixo();

        } else if (lado == 2) {
            return carta.getEsquerda();

        } else {
            return carta.getDireita();
        }
    }

    public Jogador getJogador1() {
        return jogador1;
    }

    public Jogador getJogador2() {
        return jogador2;
    }

    public Jogador getJogadorAtual() {
        return jogadorAtual;
    }

    public Tabuleiro getTabuleiro() {
        return tabuleiro;
    }

    public int getJogadas() {
        return jogadas;
    }

    public boolean terminou() {
        return jogadas == 9;
    }

    public int getCartasJogador1() {
        return tabuleiro.contarCartasDoJogador(jogador1);
    }

    public int getCartasJogador2() {
        return tabuleiro.contarCartasDoJogador(jogador2);
    }

    public List<String> getUltimasCapturas() {
        return ultimasCapturas;
    }
    public Carta getCartaRecebidaJogador1() {
        return cartaRecebidaJogador1;
    }

    public Carta getCartaRecebidaJogador2() {
        return cartaRecebidaJogador2;
    }
}
