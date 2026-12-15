package edu;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.control.Alert;

public class Main extends Application {

    private Jogo jogo;

    private Label mensagem;
    private Label placar;

    private Button[][] casas;

    private HBox cartasJogador1;
    private HBox cartasJogador2;

    private int indiceSelecionado = -1;

    private BorderPane layout;

    @Override
    public void start(Stage stage) {

        jogo = new Jogo();

        casas = new Button[3][3];

        layout = new BorderPane();
        layout.setPadding(new Insets(10));
        layout.setStyle("-fx-background-color: #171923;");

        criarTopo();
        criarTabuleiro();
        criarMaos();

        atualizarTela();

        Scene cena = new Scene(layout, 900, 680);

        stage.setTitle("Triple Triad");
        stage.setScene(cena);
        stage.setFullScreenExitHint(
            "Pressione ESC para sair da tela cheia."
        );

        stage.show();
        stage.setFullScreen(true);
        mostrarTrocaInicial();
    }
    private void mostrarTrocaInicial() {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Regra Swap");
        alerta.setHeaderText("Cartas trocadas!");

        Label jogador1 = new Label("Jogador 1 recebeu:");
        Label jogador2 = new Label("Jogador 2 recebeu:");

        jogador1.setStyle("-fx-text-fill: #75b9ff;");
        jogador2.setStyle("-fx-text-fill: #ff8585;");

        StackPane carta1 = criarVisualCarta(
            jogo.getCartaRecebidaJogador1(), 100, 130
        );

        StackPane carta2 = criarVisualCarta(
            jogo.getCartaRecebidaJogador2(), 100, 130
        );

        VBox grupo1 = new VBox(8, jogador1, carta1);
        VBox grupo2 = new VBox(8, jogador2, carta2);

        grupo1.setAlignment(Pos.CENTER);
        grupo2.setAlignment(Pos.CENTER);

        HBox cartas = new HBox(25, grupo1, grupo2);
        cartas.setAlignment(Pos.CENTER);

        alerta.getDialogPane().setContent(cartas);

        alerta.showAndWait();
    }

    private void criarTopo() {

        VBox topo = new VBox(4);

        topo.setAlignment(Pos.CENTER);
        topo.setPadding(new Insets(0, 0, 8, 0));

        Label titulo = new Label("TRIPLE TRIAD");

        titulo.setFont(Font.font("Arial", 28));
        titulo.setStyle(
            "-fx-text-fill: #e8c77b;"
            + "-fx-font-weight: bold;"
        );

        placar = new Label();

        placar.setFont(Font.font("Arial", 17));
        placar.setStyle("-fx-text-fill: white;");

        mensagem = new Label();

        mensagem.setFont(Font.font("Arial", 14));
        mensagem.setStyle("-fx-text-fill: #e8c77b;");

        topo.getChildren().addAll(titulo, placar, mensagem);

        layout.setTop(topo);
    }

    private void criarTabuleiro() {

        GridPane tabuleiro = new GridPane();

        tabuleiro.setAlignment(Pos.CENTER);
        tabuleiro.setHgap(5);
        tabuleiro.setVgap(5);

        for (int linha = 0; linha < 3; linha++) {

            for (int coluna = 0; coluna < 3; coluna++) {

                final int l = linha;
                final int c = coluna;

                Button casa = new Button();

                casa.setPrefSize(80, 90);
                casa.setMinSize(80, 90);
                casa.setMaxSize(80, 90);

                casa.setText("+");

                casa.setStyle(
                    "-fx-background-color: #35313b;"
                    + "-fx-border-color: #c9a85c;"
                    + "-fx-border-width: 2px;"
                    + "-fx-background-radius: 5px;"
                    + "-fx-border-radius: 5px;"
                    + "-fx-text-fill: #c9a85c;"
                    + "-fx-font-size: 24px;"
                );

                casa.setOnAction(event -> jogarNaPosicao(l, c));

                casas[linha][coluna] = casa;

                tabuleiro.add(casa, coluna, linha);
            }
        }

        layout.setCenter(tabuleiro);
    }

    private void criarMaos() {

        VBox maos = new VBox(4);

        maos.setAlignment(Pos.CENTER);
        maos.setPadding(new Insets(8, 0, 0, 0));

        Label titulo1 = new Label("JOGADOR 1");

        titulo1.setStyle(
            "-fx-text-fill: #75b9ff;"
            + "-fx-font-size: 14px;"
            + "-fx-font-weight: bold;"
        );

        cartasJogador1 = new HBox(8);
        cartasJogador1.setAlignment(Pos.CENTER);

        Label titulo2 = new Label("JOGADOR 2");

        titulo2.setStyle(
            "-fx-text-fill: #ff8585;"
            + "-fx-font-size: 14px;"
            + "-fx-font-weight: bold;"
        );

        cartasJogador2 = new HBox(8);
        cartasJogador2.setAlignment(Pos.CENTER);

        Button novaPartida = new Button("NOVA PARTIDA");

        novaPartida.setStyle(
            "-fx-background-color: #c9a85c;"
            + "-fx-text-fill: #171923;"
            + "-fx-font-weight: bold;"
            + "-fx-padding: 8px 20px;"
        );

        novaPartida.setOnAction(
            event -> iniciarNovaPartida()
        );

        maos.getChildren().addAll(
            titulo1,
            cartasJogador1,
            titulo2,
            cartasJogador2,
            novaPartida
        );

        layout.setBottom(maos);
    }

    private void atualizarTela() {

        placar.setText(
            "Jogador 1: " + jogo.getJogador1().getPontuacao()
            + "       |       Jogador 2: "
            + jogo.getJogador2().getPontuacao()
        );

        if (jogo.terminou()) {
            mostrarResultado();

        } else {
            mensagem.setText(
                "Vez de " + jogo.getJogadorAtual().getNome()
                + " - Selecione a primeira carta da mão."
            );
        }

        atualizarTabuleiro();
        atualizarMaos();
    }

    private void atualizarTabuleiro() {

        for (int linha = 0; linha < 3; linha++) {

            for (int coluna = 0; coluna < 3; coluna++) {

                Carta carta = jogo.getTabuleiro().getCarta(
                    linha, coluna
                );

                Button casa = casas[linha][coluna];

                if (carta != null) {

                    casa.setGraphic(
                        criarVisualCarta(carta, 75, 85)
                    );

                    casa.setText("");

                    Jogador dono = jogo.getTabuleiro().getDono(
                        linha, coluna
                    );

                    if (dono == jogo.getJogador1()) {

                        casa.setStyle(
                            "-fx-background-color: #244d75;"
                            + "-fx-border-color: #75b9ff;"
                            + "-fx-border-width: 2px;"
                        );

                    } else {

                        casa.setStyle(
                            "-fx-background-color: #753535;"
                            + "-fx-border-color: #ff8585;"
                            + "-fx-border-width: 2px;"
                        );
                    }

                    casa.setDisable(true);

                } else {

                    casa.setGraphic(null);
                    casa.setText("+");
                    casa.setDisable(jogo.terminou());

                    casa.setStyle(
                        "-fx-background-color: #35313b;"
                        + "-fx-border-color: #c9a85c;"
                        + "-fx-border-width: 2px;"
                        + "-fx-text-fill: #c9a85c;"
                        + "-fx-font-size: 24px;"
                    );
                }
            }
        }
    }

    private void atualizarMaos() {

        cartasJogador1.getChildren().clear();
        cartasJogador2.getChildren().clear();

        for (int i = 0;
                i < jogo.getJogador1().getMao().size(); i++) {

            Carta carta = jogo.getJogador1().getMao().get(i);

            Button botao = criarBotaoCarta(
                carta, i, jogo.getJogador1()
            );

            cartasJogador1.getChildren().add(botao);
        }

        for (int i = 0;
                i < jogo.getJogador2().getMao().size(); i++) {

            Carta carta = jogo.getJogador2().getMao().get(i);

            Button botao = criarBotaoCarta(
                carta, i, jogo.getJogador2()
            );

            cartasJogador2.getChildren().add(botao);
        }
    }

    private Button criarBotaoCarta(
            Carta carta, int indice, Jogador dono) {

        Button botao = new Button();

        botao.setGraphic(
            criarVisualCarta(carta, 48, 62)
        );

        botao.setPadding(new Insets(2));

        boolean jogadorDaVez = dono == jogo.getJogadorAtual();
        boolean primeiraCarta = indice == 0;

        botao.setDisable(
            jogo.terminou() || !jogadorDaVez || !primeiraCarta
        );

        if (jogadorDaVez && primeiraCarta) {

            botao.setStyle(
                "-fx-background-color: #3b4658;"
                + "-fx-border-color: #e8c77b;"
                + "-fx-border-width: 2px;"
            );

            botao.setOnAction(event -> {

                indiceSelecionado = indice;

                mensagem.setText(
                    "Carta selecionada: " + carta.getNome()
                    + ". Escolha uma casa do tabuleiro."
                );
            });

        } else {

            botao.setStyle(
                "-fx-background-color: #252936;"
                + "-fx-border-color: #555555;"
                + "-fx-border-width: 1px;"
            );
        }

        return botao;
    }

    private StackPane criarVisualCarta(
            Carta carta, double largura, double altura) {

        StackPane visual = new StackPane();

        visual.setPrefSize(largura, altura);
        visual.setMinSize(largura, altura);
        visual.setMaxSize(largura, altura);

        var caminho = getClass().getResource(carta.getImagem());

        if (caminho != null) {

            Image figura = new Image(caminho.toExternalForm());

            ImageView imagem = new ImageView(figura);

            imagem.setFitWidth(largura);
            imagem.setFitHeight(altura);
            imagem.setPreserveRatio(false);

            visual.getChildren().add(imagem);

        } else {

            visual.setStyle("-fx-background-color: #777777;");
        }

        Label cima = criarValor(carta.getCima());
        Label baixo = criarValor(carta.getBaixo());
        Label esquerda = criarValor(carta.getEsquerda());
        Label direita = criarValor(carta.getDireita());

        StackPane.setAlignment(cima, Pos.TOP_CENTER);
        StackPane.setAlignment(baixo, Pos.BOTTOM_CENTER);
        StackPane.setAlignment(esquerda, Pos.CENTER_LEFT);
        StackPane.setAlignment(direita, Pos.CENTER_RIGHT);

        visual.getChildren().addAll(
            cima, baixo, esquerda, direita
        );

        return visual;
    }

    private Label criarValor(int valor) {

        String texto;

        if (valor == 10) {
            texto = "A";
        } else {
            texto = String.valueOf(valor);
        }

        Label label = new Label(texto);

        label.setStyle(
            "-fx-background-color: rgba(0,0,0,0.85);"
            + "-fx-text-fill: white;"
            + "-fx-font-weight: bold;"
            + "-fx-font-size: 11px;"
            + "-fx-padding: 2px 4px;"
            + "-fx-background-radius: 4px;"
        );

        return label;
    }

    private void jogarNaPosicao(int linha, int coluna) {

        if (jogo.terminou()) {
            return;
        }

        if (indiceSelecionado == -1) {

            mensagem.setText(
                "Selecione primeiro a carta disponível."
            );

            return;
        }

        try {

            jogo.jogarCarta(
                linha, coluna, indiceSelecionado
            );

            indiceSelecionado = -1;

            atualizarTela();

            if (jogo.terminou()) {
                return;
            }

            if (jogo.getUltimasCapturas().isEmpty()) {

                mensagem.setText(
                    "Jogada realizada! Vez de "
                    + jogo.getJogadorAtual().getNome() + "."
                );

            } else {

                StringBuilder texto = new StringBuilder();

                for (String captura : jogo.getUltimasCapturas()) {

                    if (texto.length() > 0) {
                        texto.append(" ");
                    }

                    texto.append(captura);
                }

                mensagem.setText(texto.toString());
            }

        } catch (IllegalArgumentException
                | IllegalStateException erro) {

            mensagem.setText(erro.getMessage());
        }
    }

    private void mostrarResultado() {

        int pontos1 = jogo.getJogador1().getPontuacao();
        int pontos2 = jogo.getJogador2().getPontuacao();

        if (pontos1 > pontos2) {

            mensagem.setText("Jogador 1 venceu!");

        } else if (pontos2 > pontos1) {

            mensagem.setText("Jogador 2 venceu!");

        } else {

            mensagem.setText("Empate!");
        }
    }

    private void iniciarNovaPartida() {

        jogo = new Jogo();

        indiceSelecionado = -1;

        atualizarTela();

        mensagem.setText(
            "Nova partida iniciada! Vez do Jogador 1."
        );
        mostrarTrocaInicial();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
