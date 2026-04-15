package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class WelcomeScreen {

    public void start(Stage stage, String username) {
        stage.setTitle("My Application");

        Text greeting = new Text("Welcome, " + username + "!");
        greeting.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        greeting.setFill(Color.web("#1a1a2e"));

        Text subtitle = new Text("You are now logged in to Movie Ticket Booking.");
        subtitle.setFont(Font.font("Arial", 15));
        subtitle.setFill(Color.GRAY);

        Button logoutBtn = new Button("Log Out");
        logoutBtn.setPrefWidth(200);
        logoutBtn.setPrefHeight(42);
        logoutBtn.setStyle(
                "-fx-background-color: #c62828; -fx-text-fill: white; " +
                        "-fx-font-size: 14px; -fx-font-weight: bold; -fx-cursor: hand; -fx-background-radius: 6;"
        );

        logoutBtn.setOnAction(e -> {
            LoginWindow login = new LoginWindow();
            login.start(stage);
        });

        VBox root = new VBox(20, greeting, subtitle, logoutBtn);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(60));
        root.setStyle("-fx-background-color: #f0f2f5;");

        Scene scene = new Scene(root, 480, 300);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
