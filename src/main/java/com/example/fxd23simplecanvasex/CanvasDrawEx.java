package com.example.fxd23simplecanvasex;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;


public class CanvasDrawEx extends Application {

    Double startX = null;
    Double startY = null;
    Color color = Color.BLACK;
    private String drawType = "oval"; // Default

    private Image image;

    private Slider slider;

    @Override
    public void start(Stage primaryStage) throws Exception {

        // CONTAINERS AND SCENES
        BorderPane root = new BorderPane();

        VBox vBox = new VBox();
        vBox.setStyle("-fx-background-color: GREY");
        vBox.setAlignment(Pos.TOP_CENTER);
        vBox.setSpacing(10);

        // USED FOR HOLDING THE CANVAS
        Pane pane = new Pane();

        HBox hBox = new HBox();


        Scene scene = new Scene(root, 800, 700, Color.BLACK);

        Canvas canvas = new Canvas(700, 700);


        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Default settings

        gc.setFill(color);


        // BUTTONS

        Button drawCircle = new Button("Circle");
        drawCircle.autosize();

        drawCircle.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {

                drawType = "oval";
            }
        });


        Button drawRectangle = new Button("Rectangle");
        drawRectangle.autosize();

        drawRectangle.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                drawType = "rectangle";
            }
        });


        Button drawLines = new Button("Lines");
        drawLines.autosize();

        drawLines.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                drawType = "lines";
            }
        });


        ColorPicker colorPicker = new ColorPicker();
        colorPicker.autosize();

        colorPicker.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                color = colorPicker.getValue();
                gc.setFill(color);

            }
        });

        Button drawImage = new Button("Select Image");

        drawImage.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {

                drawType="image";
                image = selectImage();
            }
        });

        // TEXT

        TextField textField = new TextField();
        textField.setPromptText("Enter your message here");

        // TEXT BUTTON

        Button textButton = new Button("Draw text");
        textButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {

                drawType = "text";

            }
        });


        // SLIDER

        slider = new Slider(1, 100, 20);


        // PLACING THE LAYERS AND NODES

        root.setCenter(hBox);

        root.setLeft(vBox);

        vBox.getChildren().addAll(drawCircle, drawRectangle, drawLines, colorPicker, slider, textField, textButton,drawImage);

        hBox.getChildren().add(canvas);


        // gc.setFill(Color.PINK);
        // gc.fillOval(200,200,180,180);

        // gc.setFill(Color.RED);
        // gc.fillOval(210,210,160,160);


        canvas.setOnMouseDragged(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {

                if (drawType.equals("oval")) {
                    gc.fillOval(event.getX(), event.getY(), slider.getValue(), slider.getValue());
                } else if (drawType.equals("rectangle")) {
                    gc.fillRect(event.getX(), event.getY(), slider.getValue(), slider.getValue());
                } else if (drawType.equals("lines")) {
                    gc.strokeLine(event.getSceneX(), event.getY(), event.getSceneX(), 20);
                    gc.setStroke(color);
                } else if (drawType.equals("text")) {
                    gc.setFont(new Font(slider.getValue()));
                    gc.fillText(textField.getText(), event.getX(), event.getY());
                } else if (drawType.equals("image")){
                    
                    gc.drawImage(image,event.getX(),event.getY(),slider.getValue()+100,slider.getValue()+100);
                }


            }
        });

        primaryStage.setResizable(false);
        primaryStage.setTitle("Draw");
        primaryStage.setScene(scene);
        primaryStage.show();


    }

    private Image selectImage() {

        Stage stage = new Stage(); // Created in order to trigger the FileChooser dialog

        Image image = null;

        FileChooser fileChooser = new FileChooser();

        // Set extension filter
        FileChooser.ExtensionFilter extFilter =
                new FileChooser.ExtensionFilter("Images", "*.jpg", "*.png");
        fileChooser.getExtensionFilters().add(extFilter);

        // Show open file dialog
        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            System.out.println("Path to file: " + file.getPath());

            try {

                image = new Image(file.toURI().toString());


            } catch (Exception e) {

                System.out.println("There was an error trying to import the file");
                System.out.println(e.getMessage());

                // e.printStackTrace();

            }


        }

        return image;

    }

    public static void main(String[] args) {
        launch(args);
    }

}
