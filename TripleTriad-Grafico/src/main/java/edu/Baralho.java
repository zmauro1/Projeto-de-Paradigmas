package edu;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Baralho {

    private List<Carta> cartas;

    public Baralho() {
        cartas = new ArrayList<Carta>();
        carregarCartas();
        Collections.shuffle(cartas);
    }

    private void carregarCartas() {

        InputStream arquivo = getClass().getResourceAsStream(
            "/cartas/cards.csv"
        );

        if (arquivo == null) {
            throw new IllegalStateException(
                "Arquivo cards.csv nao encontrado."
            );
        }

        try {
            BufferedReader leitor = new BufferedReader(
                new InputStreamReader(arquivo, StandardCharsets.UTF_16)
            );

            String linha = leitor.readLine();

            while ((linha = leitor.readLine()) != null) {

                String[] dados = linha.split(";", 4);

                int id = Integer.parseInt(dados[0]);
                String nome = dados[1];
                String elemento = dados[3];

                String valores = dados[2]
                    .replace("[", "")
                    .replace("]", "");

                String[] partes = valores.split(",");

                int cima = 0;
                int baixo = 0;
                int esquerda = 0;
                int direita = 0;

                for (String parte : partes) {

                    String[] valor = parte.split(":");

                    String lado = valor[0].trim();
                    int numero = Integer.parseInt(valor[1].trim());

                    if (lado.equals("UP")) {
                        cima = numero;
                    } else if (lado.equals("DOWN")) {
                        baixo = numero;
                    } else if (lado.equals("LEFT")) {
                        esquerda = numero;
                    } else if (lado.equals("RIGHT")) {
                        direita = numero;
                    }
                }

                String imagem = String.format(
                    "/cartas/%03d.png", id
                );

                Carta carta = new Carta(
                    nome,
                    elemento,
                    imagem,
                    cima,
                    baixo,
                    esquerda,
                    direita
                );

                cartas.add(carta);
            }

            leitor.close();

        } catch (IOException e) {
            throw new IllegalStateException(
                "Erro ao carregar as cartas.", e
            );
        }
    }

    public Carta comprarCarta() {

        if (cartas.isEmpty()) {
            throw new IllegalStateException(
                "Nao existem mais cartas no baralho."
            );
        }

        return cartas.remove(0);
    }
}

