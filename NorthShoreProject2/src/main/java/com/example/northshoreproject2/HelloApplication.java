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

        //correctly identifies that floor 1 is full
        for(int i = 0; i < 101; i++) {
            FrontDesk.RoomList.addRoom(1, 2);
        }

        //new floor with a different kind of room
        for(int i = 0; i < 10; i++) {
            FrontDesk.RoomList.addRoom(2, 4);
        }

        System.out.println(FrontDesk.RoomList.roomsToString());

        FrontDesk.UserList.registerGuest("hamil994", "donotsteal", "Caden Hamilton");

        //doesn't let this faker register
        FrontDesk.UserList.registerGuest("hamil994", "donotsteal", "Imposter");

        //but my dog can
        FrontDesk.UserList.registerGuest("LouieTheDawg", "chee5eplea5e", "Louie Hamilton");

        //oops wrong password
        FrontDesk.UserList.bookRoom(101, "hamil994", "donutsteal");

        //success!
        FrontDesk.UserList.bookRoom(101, "hamil994", "donotsteal");

        //sorry louie that one is taken
        FrontDesk.UserList.bookRoom(101, "LouieTheDawg", "chee5eplea5e");

        //both checked in
        FrontDesk.UserList.bookRoom(102, "LouieTheDawg", "chee5eplea5e");

        System.out.println(FrontDesk.RoomList.roomsToString());

    }
}
