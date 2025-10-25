package com.example.shellsortfx;
import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import javafx.scene.text.Font;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

public class HelloApplication extends Application {
    AnchorPane pane;
    Button botao_inicio;
    private Button vet[];
    private Button bDist,bPos,bAux,bI;
    private Label num[];
    private TextFlow codigoFonte;
    private int TL;

    private List<Text> linhasCodigo = new ArrayList<>();
    public static void main(String[] args)
    {
        launch(args);
    }
    @Override
    public void start(Stage stage) throws Exception
    {
        TL=13;
        stage.setTitle("Shell Sort");
        pane = new AnchorPane();
        botao_inicio = new Button();
        botao_inicio.setLayoutX(20); botao_inicio.setLayoutY(20);
        botao_inicio.setText("Inicia...");
        pintaBotao(botao_inicio,"#e20a0a");
        botao_inicio.setOnAction(e->{ shellSortAnimado();});
        pane.getChildren().add(botao_inicio);
        vet = new Button[TL];
        int j=TL;

        for (int i = 0; i < vet.length; i++) {
            vet[i] = new Button(""+(int)(Math.random()*50+1));
            //vet[i] = new Button(""+j--);
            vet[i].setLayoutX(130+(70*i)); vet[i].setLayoutY(100);
            vet[i].setMinHeight(55); vet[i].setMinWidth(55);
            vet[i].setFont(new Font(14));
            pintaBotao(vet[i],"#4a90e2");
            pane.getChildren().add(vet[i]);
        }
        num = new Label[vet.length];
        for (int i = 0; i < vet.length; i++) {
            num[i]=new Label(String.valueOf(i));
            num[i].setLayoutX(153+(70 *i));
            num[i].setLayoutY(160);
            num[i].setTextFill(Color.WHITE);
            num[i].setFont(new Font("Arial", 13));
            pane.getChildren().add(num[i]);
        }
        codigoFonte = new TextFlow();
        codigoFonte.setLayoutX(140);
        codigoFonte.setLayoutY(285);
        codigoFonte.setPrefWidth(800);
        codigoFonte.setLineSpacing(5);
        pane.getChildren().add(codigoFonte);
        inicializarCodigoFonte();

        pane.setStyle("-fx-background-color: #1e1e1e;");

        addBotaoVariavel("TL: "+TL,"",830,350,50,220,"#ac9020;");
        bDist=addBotaoVariavel("dist: 1","",830,440,50,100,"#69096e;");
        bPos=addBotaoVariavel("pos: 0","",950,440,50,100,"#69096e;");
        bAux=addBotaoVariavel("aux: ","",830,510,50,100,"#69096e;");
        bI=addBotaoVariavel("i: ","",950,510,50,100,"#69096e;");

        Scene scene = new Scene(pane, 1200, 800);
        stage.setScene(scene);

        stage.show();
    }
    public Button addBotaoVariavel(String conteudo,String titulo,int x,int y,int minH,int minW,String cor){
        Label label=new Label(titulo);
        label.setLayoutX(x+5);
        label.setLayoutY(y-22);
        label.setTextFill(Color.WHITE);
        label.setFont(new Font("Lucida Console", 16));
        pane.getChildren().add(label);

        Button b =new Button(conteudo);
        b.setLayoutX(x);b.setLayoutY(y);
        b.setMinHeight(minH);b.setMinWidth(minW);
        b.setStyle("-fx-background-color: #2d2d2d;"+
                "-fx-text-fill: white;" +
                "-fx-border-color:"+cor+";"+
                "-fx-border-width: 2;" +
                "-fx-font-size: 20px;"+
                "-fx-border-radius: 10;"+
                "-fx-background-radius: 10;");

        pane.getChildren().add(b);

        return b;
    }
    public void moveAux(int i,int dist)
    {
        Task<Void> task = new Task<Void>(){
            @Override
            protected Void call() {
                pintaBotao(vet[i],"#d2630d");
                for (int k = 0; k < 10; k++) {
                    Platform.runLater(() -> vet[i].setLayoutY(vet[i].getLayoutY() + 8));
                    Platform.runLater(() -> num[i].setLayoutY(num[i].getLayoutY() + 8));
                    try {
                        Thread.sleep(30);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                try {
                    Thread.sleep(700);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                pintaBotao(vet[i-dist],"#d2630d");
                return null;
            }
        };
        Thread thread = new Thread(task);
        thread.start();
    }
    public void deslocaAux(double x,int pos,Button aux,int i)
    {
        Task<Void> task = new Task<Void>(){
            @Override
            protected Void call() {

                double dist = (aux.getLayoutX() - x )/ 10.0;
                for (int k = 0; k < 10; k++) {
                    Platform.runLater(() -> aux.setLayoutX(aux.getLayoutX() - dist));
                    //Platform.runLater(() -> vet[j].setLayoutX(vet[j].getLayoutX() - dist));

                    try {
                        Thread.sleep(30);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                for (int k = 0; k < 10; k++) {
                    Platform.runLater(() -> aux.setLayoutY(aux.getLayoutY() - 8));
                    //Platform.runLater(() -> vet[j].setLayoutY(vet[j].getLayoutY() + 5));
                    try {
                        Thread.sleep(30);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                for (int k = 0; k < 10; k++) {
                    Platform.runLater(() -> num[i].setLayoutY(num[i].getLayoutY() - 8));
                    try {
                        Thread.sleep(30);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                pintaBotao(aux,"#4a90e2");
                vet[pos]=aux;
                return null;
            }
        };
        Thread thread = new Thread(task);
        thread.start();
    }
    public void pintaBotao(Button b,String cor){
        Platform.runLater(()->b.setStyle(
                "-fx-background-color: #2d2d2d;" +
                        "-fx-text-fill: white;" +
                        "-fx-border-color: "+cor+";"+
                        "-fx-border-width: 1;" +

                        "-fx-font-size: 20px;"+
                        "-fx-border-radius: 27;"+
                        "-fx-background-radius: 22;"
        ));
    }
    public void move_botoes(double x,int i, int j)
    {
        Task<Void> task = new Task<Void>(){
            @Override
            protected Void call() {
                for (int k = 0; k < 10; k++) {
                    //Platform.runLater(() -> vet[i].setLayoutY(vet[i].getLayoutY() + 5));
                    Platform.runLater(() -> vet[j].setLayoutY(vet[j].getLayoutY() - 6));
                    try {
                        Thread.sleep(30);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                double dist = (vet[j].getLayoutX() - x) / 10.0;
                for (int k = 0; k < 10; k++) {
                    //Platform.runLater(() -> vet[i].setLayoutX(vet[i].getLayoutX() + dist));
                    Platform.runLater(() -> vet[j].setLayoutX(vet[j].getLayoutX() - dist));

                    try {
                        Thread.sleep(30);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                pintaBotao(vet[j],"#4a90e2");
                for (int k = 0; k < 10; k++) {
                    //Platform.runLater(() -> vet[i].setLayoutY(vet[i].getLayoutY() - 5));
                    Platform.runLater(() -> vet[j].setLayoutY(vet[j].getLayoutY() + 6));
                    try {
                        Thread.sleep(30);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                vet[i]=vet[j];
                return null;
            }
        };
        Thread thread = new Thread(task);
        thread.start();
    }

    public void inicializarCodigoFonte() {
        String[] linhas = {
                "public void ShellSort(){",
                "    int dist = 1,pos = 0,aux,i;",
                " ",
                "    while(dist < TL)",
                "        dist = dist*2;",
                "    dist = dist/2;",
                " ",
                "    while(dist > 0){",
                "        for (i = dist; i < TL; i++){",
                "            aux = vet[i];",
                "            pos = i;",
                "            while (pos >= dist && aux < vet[pos-dist]){",
                "                vet[pos] = vet[pos-dist];",
                "                pos = pos-dist;",
                "            }",
                "            vet[pos] = aux;",
                "        }",
                "        dist = dist/2;",
                "    }",
                "}"
        };

        codigoFonte.getChildren().clear();
        linhasCodigo.clear();

        for (String linha : linhas) {
            Text t = new Text(linha + "\n");
            t.setStyle("-fx-fill: #CCCCCC; -fx-font-family: \"Lucida Console\"; -fx-font-size: 18;");
            linhasCodigo.add(t);
            codigoFonte.getChildren().add(t);
        }
    }
    public void flashButton(Button button) {
        FadeTransition ft = new FadeTransition(Duration.millis(200), button);
        ft.setFromValue(1.0);
        ft.setToValue(0.3);
        ft.setCycleCount(2);
        ft.setAutoReverse(true);
        ft.play();
    }
    public void pintarLinhaCodigo(int linhaAtual,int tempo) {
        Platform.runLater(() -> {
            for (int i = 0; i < linhasCodigo.size(); i++) {
                Text linha = linhasCodigo.get(i);
                if (i == linhaAtual) {
                    linha.setStyle("-fx-fill: #038a03; -fx-font-weight: bold; -fx-font-family: \"Lucida Console\"; -fx-font-size: 18;");
                    new Thread(() -> {
                        try {
                            Thread.sleep(tempo);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        Platform.runLater(() -> {
                            linha.setStyle("-fx-fill: #CCCCCC; -fx-font-family: \"Lucida Console\"; -fx-font-size: 18;");
                        });
                    }).start();
                } else {
                    linha.setStyle("-fx-fill: #CCCCCC; -fx-font-family: \"Lucida Console\"; -fx-font-size: 18;");
                }
            }
        });
        try {
            Thread.sleep(tempo);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private int getValor(Button b) {
        return Integer.parseInt(b.getText());
    }
    public void shellSortAnimado() {
        pintaBotao(botao_inicio,"#12db16");
        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                int pos;
                double x;
                int dist=1;
                Button aux;
                pintarLinhaCodigo(3,500);
                while(dist < TL) {
                    dist = dist * 2;
                    int finalDist = dist;
                    Platform.runLater(() -> bDist.setText("dist: "+ finalDist));flashButton(bDist);
                    pintarLinhaCodigo(4,500);
                    pintarLinhaCodigo(3,500);
                }
                dist=dist/2;
                int finalDist = dist;
                Platform.runLater(() -> bDist.setText("dist: "+ finalDist));flashButton(bDist);
                pintarLinhaCodigo(5,500);
                pintarLinhaCodigo(7,500);
                while(dist>0){
                    int finalDist2 = dist;
                    Platform.runLater(() -> bI.setText("i: "+ finalDist2));flashButton(bI);
                    pintarLinhaCodigo(8,500);
                    for (int i = dist; i < TL; i++) {
                        aux=vet[i];
                        int finalAux = getValor(aux);
                        Platform.runLater(() -> bAux.setText("aux: "+ finalAux));flashButton(bAux);

                        moveAux(i,dist);
                        pintarLinhaCodigo(9,600);
                        pos=i;
                        int finalPos = pos;
                        Platform.runLater(() -> bPos.setText("pos: "+ finalPos));flashButton(bPos);
                        pintarLinhaCodigo(10,500);
                        x=vet[pos].getLayoutX();

                        boolean entrou=false;
                        pintarLinhaCodigo(11,600);
                        while (pos>=dist && getValor(aux)< getValor(vet[pos-dist])) {

                            move_botoes(x,pos, pos-dist);
                            pintarLinhaCodigo(12,1000);

                            x-=70*dist;
                            pos=pos-dist;
                            int finalPos2 = pos;
                            Platform.runLater(() -> bPos.setText("pos: "+ finalPos2));flashButton(bPos);
                            if(pos>=dist){
                                pintaBotao(vet[pos-dist],"#d2630d");
                            }
                            entrou=true;

                            pintarLinhaCodigo(13,500);
                            pintarLinhaCodigo(11,600);
                        }
                        if(!entrou)
                            pintaBotao(vet[pos-dist],"#4a90e2");
                        else{
                            if(pos>=dist)
                                pintaBotao(vet[pos-dist],"#4a90e2");
                            pintaBotao(vet[pos],"#4a90e2");
                        }
                        deslocaAux(x,pos,aux,i);
                        pintarLinhaCodigo(15,1000);
                        int finalI = i+1;

                        Platform.runLater(() -> bI.setText("i: "+ finalI));flashButton(bI);
                        pintarLinhaCodigo(8,500);
                    }
                    dist=dist/2;
                    int finalDist1=dist;
                    Platform.runLater(() -> bDist.setText("dist: "+ finalDist1));flashButton(bDist);
                    pintarLinhaCodigo(17,500);
                    pintarLinhaCodigo(7,500);
                }
                for (int i = 0; i < vet.length; i++) {
                    int finalI = i;
                    pintaBotao(vet[finalI],"#12db16");
                }
                return null;
            }
        };
        Thread thread = new Thread(task);
        thread.start();
    }
}