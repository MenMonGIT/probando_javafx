package com.example.crapsgame02jemm;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
    stage.setTitle("Craps Game");
    /*
    Text text = new Text("Hello Crap Game!");
    VBox root = new VBox();
    root.getChildren().add(text);
    Scene scene=new Scene(root, 300, 400);
    Button button = new Button("Click me!");
    root.getChildren().add(button);
    stage.setScene(scene);
     *///manual

        //Ahora utilizando el Scene Builder
    FXMLLoader fxmlLoader= new FXMLLoader(getClass().getResource("/com/example/crapsgame02jemm/game-view.fxml"));
    Parent root = fxmlLoader.load();
    Scene scene= new Scene(root,300,400);
    stage.setScene(scene);
    stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}