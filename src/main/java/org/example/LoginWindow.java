package org.example;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class LoginWindow extends Application {

    public void start(Stage stage) {
        stage.setTitle("LoginWindow");
        Text title = new Text("Movie Ticket Booking");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setFill(Color.web("#1a1a2e"));

        Text subtitle = new Text("Sign in to your account");
        subtitle.setFont(Font.font("Arial", 14));
        subtitle.setFill(Color.GRAY);

        Label userLabel = new Label("Username");
        userLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");
        usernameField.setPrefHeight(38);

        Label passLabel = new Label("Password");
        passLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        passwordField.setPrefHeight(38);

        Label errorLabel = new Label("");
        errorLabel.setTextFill(Color.RED);
        errorLabel.setFont(Font.font("Arial", 12));
        errorLabel.setWrapText(true);

        // --- Buttons ---
        Button loginBtn = new Button("Log In");
        loginBtn.setPrefWidth(Double.MAX_VALUE);
        loginBtn.setPrefHeight(40);
        loginBtn.setStyle(
                "-fx-background-color: #1a1a2e; -fx-text-fill: white; " +
                        "-fx-font-size: 14px; -fx-font-weight: bold; -fx-cursor: hand; -fx-background-radius: 6;"
        );

        Hyperlink registerLink = new Hyperlink("Don't have an account? Register here");
        registerLink.setFont(Font.font("Arial", 13));

        VBox form = new VBox(10,
                userLabel, usernameField,
                passLabel, passwordField,
                errorLabel,
                loginBtn,
                registerLink
        );
        form.setPadding(new Insets(30));
        form.setMaxWidth(360);
        form.setAlignment(Pos.TOP_LEFT);
        form.setStyle(
                "-fx-background-color: white; -fx-background-radius: 12; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 12, 0, 0, 4);"
        );

        VBox header = new VBox(4, title, subtitle);
        header.setAlignment(Pos.CENTER);

        VBox root = new VBox(20, header, form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #f0f2f5;");

        loginBtn.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText();

            if (username.isEmpty() || password.isEmpty()) {
                errorLabel.setText("Please fill in all fields.");
                return;
            }

            String loggedInUser = UserStore.validateLogin(username, password);
            if (loggedInUser != null) {
                WelcomeScreen welcome = new WelcomeScreen();
                welcome.start(stage, loggedInUser);
            } else {
                errorLabel.setText("Incorrect username or password.");
                passwordField.clear();
            }
        });

        registerLink.setOnAction(e -> {
            RegistrationWindow reg = new RegistrationWindow();
            reg.start(stage);
        });

        passwordField.setOnAction(e -> loginBtn.fire());

        Scene scene = new Scene(root, 480, 420);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
    public static void main(String[] args){
        launch(args);
    }
}
