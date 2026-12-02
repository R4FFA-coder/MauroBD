package br.edu.uninter;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Teste extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        // 1. Criar os componentes (ainda soltos na memória)
        Label instrucao = new Label("Digite seu nome:");
        TextField campoNome = new TextField();
        campoNome.setPromptText("Ex: Rafael"); // Texto fantasma de dica

        Button botao = new Button("Aperte Aqui");
        Label resposta = new Label();

// 2. Definir a lógica do evento (o que acontece ao clicar)
        botao.setOnAction(event -> {
            String nome = campoNome.getText().trim();
            if (nome.isEmpty()) {
                resposta.setText("Por favor, digite um nome!");
            } else {
                resposta.setText("Olá, " + nome + "! Bem-vindo ao JavaFX.");
            }
        });

// 3. Organizar em um layout vertical (10px de espaço entre cada item)
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));       // Margem interna de 20px nas 4 bordas
        layout.setAlignment(Pos.CENTER);         // Centraliza os filhos dentro da VBox
        layout.getChildren().addAll(instrucao, campoNome, botao, resposta);

// 4. Montar Cena e Palco
        Scene scene = new Scene(layout, 1280, 720);
        primaryStage.setTitle("Prática 1 - Eventos");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}

