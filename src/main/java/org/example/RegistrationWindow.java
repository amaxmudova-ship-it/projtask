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
import java.io.IOException;

public class RegistrationWindow extends Application {

    public void start (Stage stage) {
        stage.setTitle("Register");

        Text title = new Text("Create an Account");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setFill(Color.web("#1a1a2e"));

        Label userLabel = new Label("Username");
        userLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        TextField usernameField = new TextField();
        usernameField.setPromptText("Choose a username");
        usernameField.setPrefHeight(38);

        Label emailLabel = new Label("Email");
        emailLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        emailField.setPrefHeight(38);

        Label passLabel = new Label("Password");
        passLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Create a password");
        passwordField.setPrefHeight(38);

        Label confirmLabel = new Label("Confirm Password");
        confirmLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Repeat your password");
        confirmField.setPrefHeight(38);


        Label messageLabel = new Label("");
        messageLabel.setWrapText(true);
        messageLabel.setFont(Font.font("Arial", 12));

        Button registerBtn = new Button("Register");
        registerBtn.setPrefWidth(Double.MAX_VALUE);
        registerBtn.setPrefHeight(40);
        registerBtn.setStyle(
                "-fx-background-color: #1a1a2e; -fx-text-fill: white; " +
                        "-fx-font-size: 14px; -fx-font-weight: bold; -fx-cursor: hand; -fx-background-radius: 6;"
        );

        Hyperlink backLink = new Hyperlink("Already have an account? Log in");
        backLink.setFont(Font.font("Arial", 13));

        VBox form = new VBox(8,
                userLabel, usernameField,
                emailLabel, emailField,
                passLabel, passwordField,
                confirmLabel, confirmField,
                messageLabel,
                registerBtn,
                backLink
        );
        form.setPadding(new Insets(30));
        form.setMaxWidth(380);
        form.setAlignment(Pos.TOP_LEFT);
        form.setStyle(
                "-fx-background-color: white; -fx-background-radius: 12; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 12, 0, 0, 4);"
        );

        VBox root = new VBox(20, title, form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #f0f2f5;");

        registerBtn.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String email    = emailField.getText().trim();
            String password = passwordField.getText();
            String confirm  = confirmField.getText();

            if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                showError(messageLabel, "All fields are required.");
                return;
            }
            if (!email.contains("@") || !email.contains(".")) {
                showError(messageLabel, "Please enter a valid email address.");
                return;
            }
            if (!password.equals(confirm)) {
                showError(messageLabel, "Passwords do not match.");
                confirmField.clear();
                return;
            }
            if (password.length() < 6) {
                showError(messageLabel, "Password must be at least 6 characters.");
                return;
            }
            if (UserStore.usernameExists(username)) {
                showError(messageLabel, "Username already taken. Please choose another.");
                return;
            }
            if (UserStore.emailExists(email)) {
                showError(messageLabel, "An account with this email already exists.");
                return;
            }

            // Save user
            try {
                UserStore.saveUser(username, password, email);
                messageLabel.setTextFill(Color.web("#2e7d32"));
                messageLabel.setText("Account created successfully! Redirecting to login...");

                // Go back to login after a short pause
                javafx.animation.PauseTransition pause = new javafx.animation.PauseTransition(
                        javafx.util.Duration.seconds(1.5)
                );
                pause.setOnFinished(ev -> {
                    LoginWindow login = new LoginWindow();
                    login.start(stage);
                });
                pause.play();

            } catch (IOException ex) {
                showError(messageLabel, "Error saving user data: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        backLink.setOnAction(e -> {
            LoginWindow login = new LoginWindow();
            login.start(stage);
        });

        Scene scene = new Scene(root, 480, 560);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private void showError(Label label, String message) {
        label.setTextFill(Color.RED);
        label.setText(message);
    }
}
