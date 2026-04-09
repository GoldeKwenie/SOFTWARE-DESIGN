package com.mycompany.demosampleproj;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Text;
import javafx.scene.input.MouseButton;


/**
 * JavaFX App
 */
public class App extends Application {


    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

     
        Polygon polygon = new Polygon(
                200.0, 80.0,
                250.0, 120.0,
                230.0, 180.0,
                170.0, 180.0,
                150.0, 120.0
        );
        polygon.setFill(Color.DODGERBLUE);
        polygon.setStroke(Color.BLACK);

        Text polyText = new Text(180, 140, "Polygon");

       
        Circle circle = new Circle(305, 140, 50);
        circle.setFill(Color.GOLD);
        circle.setStroke(Color.BLACK);

        Text circleText = new Text(285, 145, "Circle");

       
        Ellipse ellipse = new Ellipse(420, 140, 60, 40);
        ellipse.setFill(Color.HOTPINK);
        ellipse.setStroke(Color.BLACK);

        Text ellipseText = new Text(395, 145, "Ellipse");

       

        polygon.setOnMouseClicked(event -> {
            polyText.setText("Quenie"); 
            applyDarkTheme(root, polyText, circleText, ellipseText);
        });

        circle.setOnMouseClicked(event -> {
            circleText.setText("Bangay"); 
            applyDarkTheme(root, polyText, circleText, ellipseText);
        });

        ellipse.setOnMouseClicked(event -> {
            ellipseText.setText("Golde"); // Last Name
            applyDarkTheme(root, polyText, circleText, ellipseText);
        });

        root.getChildren().addAll(
                polygon, circle, ellipse,
                polyText, circleText, ellipseText
        );

        Scene scene = new Scene(root, 600, 400);

        stage.setTitle("Shapes Activity");
        stage.setScene(scene);
        stage.show();
    }

  
    private void applyDarkTheme(Pane root,
                               Text polyText, Text circleText, Text ellipseText) {

       
        root.setStyle("-fx-background-color: black;");

        
        polyText.setFill(Color.WHITE);
        circleText.setFill(Color.WHITE);
        ellipseText.setFill(Color.WHITE);
    }

    public static void main(String[] args) {
        launch();
    }

}
