//TODO criar a logica do evento do botao para calcular o IMC, precisa aprender a transformar o campoAltura e campoPeso para Double

package br.edu.uninter;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Background;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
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
        Text titulo = new Text("Programa do Rafael para calcular o IMC");
        titulo.setTranslateY(-300);
        titulo.setTranslateX(800);
        titulo.setScaleX(3);
        titulo.setScaleY(3);

        Label instrucao = new Label("Preencha os dados abaixo:"); // Mensagem orientando usuario
        transformText(instrucao);
        campoAltura = new TextField(); // inicializa o objeto da classe
        campoAltura.setPromptText("Digite sua Altura. Ex: 1.75");
        campoAltura.setMaxWidth(200);

        campoPeso = new TextField();
        campoPeso.setPromptText("Digite seu peso Ex: 69.99");
        campoPeso.setMaxWidth(200);

        return new VBox(10,titulo,instrucao, campoAltura, campoPeso);
    }

    private Parent botao(){ // criar o botao para calcular o IMC


        Button botao = new Button("Calcular IMC"); // criado o objeto do tipo Button
        botao.setOnAction(event -> System.out.println(new CalculoIMC().calcularImc(105.2,1.82))); // set a açao para mostrar o resultado do calculo na tela
        return botao;
    }

    private VBox layout(){ // Container Root, onde ficara os nodos filhos com todos os elementos na tela
        VBox layout = new VBox(10);  // nodo root criado, com espacamento entre elementos de 10px
        layout.setPadding(new Insets(10));
        layout.setAlignment(Pos.CENTER_LEFT);
        layout.getChildren().addAll(rect(), instrucoes(), botao()); // metodo para listar todos os nodos filhos e adicionar os nodos com os elementos criados
        layout.setBackground(Background.fill(Color.GRAY)); // desenhar um fundo cinza na janela
        return layout;

    }

    @Override
    public void start(Stage primaryStage) throws Exception {

        /*campo para controle de eventos*/



        primaryStage.setFullScreen(false); // definir modo tela cheia
        primaryStage.setMinWidth(800); // definir o tamanho Minimo da janela em largura
        primaryStage.setMinHeight(600); // minimo em altura
        primaryStage.setScene(new Scene(layout()));
        primaryStage.setTitle("Calculadora de Massa Corporal"); // definir o nome mostrado na barra da janela
        primaryStage.show();


    }

}