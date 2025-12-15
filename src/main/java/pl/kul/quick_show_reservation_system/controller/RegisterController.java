package pl.kul.quick_show_reservation_system.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Button;
import pl.kul.quick_show_reservation_system.model.UserModel;
import pl.kul.quick_show_reservation_system.service.UserService;
import pl.kul.quick_show_reservation_system.utils.Dialogs;
import pl.kul.quick_show_reservation_system.utils.SceneChanger;

import java.io.IOException;

public class RegisterController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private TextField firstNameField;
    @FXML
    private TextField lastNameField;
    @FXML
    private Button registerButton;
    @FXML
    private Button backButton;


    private final UserService userService = new UserService();

    @FXML
    private void initialize() {
        registerButton.setOnAction(event -> registerUser());
    }

    private void registerUser() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();

        UserModel newUser = new UserModel();
        newUser.setUsername(username);
        newUser.setPassword(password);
        newUser.setFirstName(firstName);
        newUser.setLastName(lastName);

        try {
            if (userService.checkUserExists(username)) {
                Dialogs.showErrorDialog("Błąd rejestracji", "Rejestracja użytkownika nieudana.", "Użytkownik już istnieje.");
                return;
            }

            userService.saveUser(newUser);
            Dialogs.showInformationDialog("Rejestracja udana", null, "Pomyślnie zarejestrowano użytkownika. Możesz się teraz zalogować.\n");
            showLoginScreen();
        } catch (IOException e) {
            Dialogs.showErrorDialog("Błąd rejestracji", "Rejestracja użytkownika nieudana.", "Błąd: " + e.getMessage());
        }
    }

    private void showLoginScreen() {
        ActionEvent event = new ActionEvent(registerButton, null);
        SceneChanger.changeScene(event, "/pl.kul.quick_show_reservation_system.view/login.fxml", false);
    }

    @FXML
    private void handleBackAction(ActionEvent event) {
        SceneChanger.changeScene(event, "/pl.kul.quick_show_reservation_system.view/startscreen.fxml",false);
    }
}
