package com.example.fxd23simplecanvasex;


import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.SVGPath;
import javafx.stage.Stage;

public class Test2DGfx extends Application{

    public int btnCnt = 0;
    @Override
    public void start(Stage primaryStage) throws Exception {

        //Los rechtanglos
        Rectangle rec = new Rectangle(10,200,200,100);
        rec.setFill(Color.GREEN);
        rec.setArcHeight(50);
        rec.setArcWidth(50);

        rec.setStyle("-fx-stroke-dash-array:15 10;-fx-stroke-width:4;-fx-stroke:red;");


        Circle cir = new Circle(100,200,50);
        cir.setFill( Color.BLUE);
















        //triangle (SVG commands M=Move to, L=Line to, Z=close path)
        SVGPath svg = new SVGPath();
        svg.setContent("M250,100 L200,150 L300,150 Z");
        svg.setFill(Color.RED);
        svg.setStroke(Color.GREEN);


        Button btn = new Button("Triangle");
        btn.setLayoutY(200);
        btn.setLayoutX(200);
        btn.setId("btnHello");
        btn.setScaleX(2.0);
        btn.setScaleY(2.0);
        btn.setOnAction(new EventHandler<ActionEvent>() {
                            @Override
                            public void handle(ActionEvent event) {
                                btnCnt++;
                                if( btnCnt%2 == 1 )
                                    btn.setStyle("-fx-background-color: blue");
                                else
                                    btn.setStyle("-fx-background-color: pink");
                            }
                        }
        );




        Pane pane = new Pane();
        pane.getChildren().add(rec);
        pane.getChildren().add(cir);
        pane.getChildren().add(btn);

        //cir.toBack();

        pane.getChildren().add(svg);

        Scene scene = new Scene(pane ,600,600);

        scene.getStylesheets().add(getClass().getResource("MyStyle.css").toExternalForm());

        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
