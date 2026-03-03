package com.commit.commit.controller;

import com.commit.commit.api.ApiClient;
import com.commit.commit.config.AppConfig;
import com.commit.commit.dto.LoginRequest;
import com.commit.commit.service.AuthService;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LoginController {

    @FXML private Button cancelBtn_login;
    @FXML private Button loginBtn_login;
    @FXML private TextField loginText_login;
    @FXML private PasswordField passwordText_login;
    @FXML private ProgressIndicator spinner;
    @FXML private Label statusLabel;
    @FXML private Label mainLabel;

    private final AuthService authService =
            new AuthService(new ApiClient(AppConfig.apiBaseUrl()));

    @FXML
    private void onLogin(ActionEvent event) {
        String login = loginText_login.getText();
        String password = passwordText_login.getText();

        if(login == null || login.isBlank() || password == null || password.isBlank()){
            return;
        }

        Task<String> task = new Task<String>() {
            @Override
            protected String call() throws Exception {
                return authService.login(new LoginRequest(login, password));
            }
        };

        spinner.visibleProperty().bind(task.runningProperty());
        statusLabel.textProperty().bind(task.messageProperty());
        mainLabel.setVisible(false);
        loginBtn_login.disableProperty().bind(task.runningProperty());

        task.setOnSucceeded(e -> {
            String responseJson = task.getValue();

            System.out.println("Login OK");
            System.out.println(responseJson);

            statusLabel.textProperty().unbind();
            statusLabel.setText("");
            mainLabel.setVisible(true);
        });

        task.setOnFailed(e -> {
            Throwable ex = task.getException();

            System.out.println("Login ERROR");
            System.out.println(ex.getMessage());

            statusLabel.textProperty().unbind();
            statusLabel.setText("Błąd logowania");
            mainLabel.setVisible(true);
        });

        new Thread(task).start();

//        loginBtn_login.setDisable(true);
//        System.out.println("Login: " + login);
//        System.out.println("Password: " + password);
//
//        new Thread(() -> {
//            try {
//                String responseJson = authService.login(new LoginRequest(login, password));
//
//                Platform.runLater(() -> {
//                    loginBtn_login.setDisable(false);
//                    System.out.println("Login OK");
//                    System.out.println(responseJson);
//
//                    //  Poprawne logowanie
//                    //  zamnkiecie okna logowania
//                    //  otwarcie nowego okna
//                });
//            } catch (Exception e) {
//                Platform.runLater(() -> {
//                    loginBtn_login.setDisable(false);
//                    System.out.println("Login ERROR");
//                    System.out.println(e.getMessage());
//
//                    //  błąd przy logowaniu
//                });
//            }
//        }).start();
    }

    @FXML
    private void onCancel(ActionEvent event) {
        loginText_login.clear();
        passwordText_login.clear();
    }
}
