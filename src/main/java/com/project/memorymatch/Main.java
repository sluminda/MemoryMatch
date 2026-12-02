package com.project.memorymatch;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    public static void main(String[] args) {
        Application.launch(Main.class, args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/com/project/memorymatch/game.fxml")
        );

        Parent layout = loader.load();
        Scene scene = new Scene(layout, 420, 360);

        stage.setTitle("Memory Match");
        stage.setScene(scene);
        stage.show();
    }
}