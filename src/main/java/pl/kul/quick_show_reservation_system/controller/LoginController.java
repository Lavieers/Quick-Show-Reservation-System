package pl.kul.quick_show_reservation_system.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import pl.kul.quick_show_reservation_system.service.ReservationService;
import pl.kul.quick_show_reservation_system.service.UserService;
import pl.kul.quick_show_reservation_system.utils.Dialogs;
import pl.kul.quick_show_reservation_system.utils.SceneChanger;
import java.io.IOException;
import java.util.logging.Logger;
import java.util.logging.Level;

public class LoginController {

    private static final Logger LOGGER = Logger.getLogger(LoginController.class.getName());

    @FXML
    private Button backButton;
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;


    private final UserService userService = new UserService();
    private static String loggedInUsername;
    public static void setLoggedInUsername(String username) {
        loggedInUsername = username;
    }


    @FXML
    private void handleLogin(ActionEvent event) {
        String username = usernameField.getText();
        String password = passwordField.getText();

        try {
            if (userService.checkPassword(username, password)) {
                loggedInUsername = username;

                ReservationService reservationService = new ReservationService();
                reservationService.updateReservations();

                SceneChanger.changeScene(event, "/pl.kul.quick_show_reservation_system.view/dashboard.fxml", false);
            } else {
                Dialogs.showErrorDialog("Błąd logowania","Nie udało się zalogować.", "Zła nazwa użytkownika lub hasło.");
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Błąd logowania", e);
            Dialogs.showErrorDialog("Błąd logowania","Nie udało się zalogować.", "Zła nazwa użytkownika lub hasło.");
        }
    }
    public static String getLoggedInUsername() {
        return loggedInUsername;
    }

    @FXML
    private void handleBackAction(ActionEvent event) {
        SceneChanger.changeScene(event, "/pl.kul.quick_show_reservation_system.view/startscreen.fxml", false);
    }
}
