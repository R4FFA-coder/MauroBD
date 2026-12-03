//TODO criar a logica do evento do botao para calcular o IMC, precisa aprender a transformar o campoAltura e campoPeso para Double

package br.edu.uninter;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Background;
import javafx.scene.layout.Border;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.control.*;

public class CalculadoraIMC extends Application {
    private TextField campoAltura;
    private TextField campoPeso;

    private Parent rect(){ // nodo que desenha um retangulo
        Rectangle box = new Rectangle(300,100,Color.BLUE);
        transform(box);

        return new Pane(box);
    }
    private void transform(Rectangle box) { // metodo para aplicar transformacoes ao nodo
        box.setTranslateX(0);
        box.setTranslateY(-300);
        box.setScaleX(1);
        box.setScaleY(1);
        box.setRotate(30);

    }
    private void transformText(Label instrucoes){
        instrucoes.setScaleX(2);
        instrucoes.setScaleY(2);
        instrucoes.setTranslateX(80);
        instrucoes.setTranslateY(0);
    }

    private Parent instrucoes() { // metodo que criei os objetos como textos e campos para altura e peso
        Label instrucao = new Label("Preencha os dados abaixo:"); // Mensagem orientando usuario
        transformText(instrucao);
        campoAltura = new TextField(); // inicializa o objeto da classe
        campoAltura.setPromptText("Digite sua Altura. Ex: 1.75");

        campoPeso = new TextField();
        campoPeso.setPromptText("Digite seu peso Ex: 69.99");

        return new VBox(10,instrucao, campoAltura, campoPeso);
    }

    private Parent botao(){


        Button botao = new Button("Calcular IMC");
//        botao.setOnAction(event -> new CalculoIMC().calcularImc();

        return botao;
    }

    private VBox layout(){
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(rect(), instrucoes(), botao());
        layout.setBackground(Background.fill(Color.GRAY));
        return layout;

    }

    @Override
    public void start(Stage primaryStage) throws Exception {

        /*campo para controle de eventos*/



        primaryStage.setFullScreen(false);
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(600);
        primaryStage.setScene(new Scene(layout()));
        primaryStage.setTitle("Calculadora de Massa Corporal");
        primaryStage.show();


    }

}