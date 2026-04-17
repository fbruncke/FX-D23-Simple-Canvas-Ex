package com.example.fxd23simplecanvasex;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Pane p = new Pane();

        Canvas canvas = new Canvas(400,400);
        p.getChildren().addAll(canvas);

        GraphicsContext gc = canvas.getGraphicsContext2D();

        gc.setFill(Color.BLUEVIOLET);
        gc.fillRect(50,50,100,100);

        gc.setFill(Color.GREEN);
        gc.fillOval(80,80,80,80);

        gc.setStroke(Color.YELLOW);
        gc.setLineWidth(20);
        gc.moveTo(180,100);
        gc.lineTo(180,150);
        gc.stroke();


        gc.clearRect(110,110,20,20);

        gc.setStroke(Color.GREEN);
        gc.setLineWidth(5.0);
        gc.strokeLine(50, 50, 100, 100);

        gc.setStroke(Color.PINK);
        gc.setFont(new Font("Comic sans", 32));
        gc.strokeText("Hello in pink", 200,200);

        Scene scene = new Scene(p, 600, 400);
        stage.setTitle("Hello canvas!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}