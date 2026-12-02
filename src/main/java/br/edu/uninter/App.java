package br.edu.uninter;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application { // Classe App que herda a classe Application com seus metodos
    @Override
    public void start(Stage primaryStage) { // Parte principal do codigo, onde Stage = é a janela criada do OS
        Button btn = new Button("Saudar!"); // Cria na memoria um objeto com o nome botao do tipo 'button'
        btn.setOnAction(event -> System.out.println("Adicionado: Rafael Reis de Lima Araújo")); /* escutar se um evento como click do mouse aconteceu no botão, como eventhandler só tem um evento, usa se funcao
        lambda 'event -> System.Out.Println(""); */

        Label resposta = new Label();



        // criando componentes na memoria
        Label instrucao = new Label("Digite seu nome: ");
        TextField campoNome = new TextField();
        campoNome.setPromptText("Ex: Rafael"); // texto fantasma como exemplo

        // Criando o nodo root e o Scene
        StackPane root = new StackPane(); // Container root que onde os elementos sao criados, todos os nodes filhos herdam do nodo rcleaoot
        root.getChildren().add(btn); // retorna a lista de nós existente e adiciona o objeto btn dentro do container

        Scene scene = new Scene(root, 1280, 720); // interface da janela com os elementos e containers.

        primaryStage.setTitle("Programa do Rafael"); // Setar o titulo da janela
        primaryStage.setScene(scene); // configurar a interface na janela
        primaryStage.show(); // obrigatorio, para mostrar a janela do sistema
    }}