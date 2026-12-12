package com.example.northshoreproject2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        stage.setTitle("North Shore Hotel");
        stage.show();

        System.out.println("Hi");
        Pane ui = new Pane();
        Scene scene = new Scene(ui, 320, 240);
        Label label1 = new Label("Welcome to North Shore Hotel!");
        ui.getChildren().add(label1);


        stage.setScene(scene);

        for(int i = 0; i < 100; i++) {
            FrontDesk.RoomList.addRoom(1, 2);
        }

        System.out.println(FrontDesk.RoomList.roomsToString());

    }
}
