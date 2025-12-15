package pl.kul.quick_show_reservation_system.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReservationStatusController {

    @FXML
    private ListView<String> reservationListView;

    @FXML
    public void initialize() {
        loadReservations();
    }

    private void loadReservations() {
        try (BufferedReader reader = new BufferedReader(new FileReader("database/reservations.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length >= 2) {
                    String username = parts[0];
                    String seatId = parts[1];
                    reservationListView.getItems().add("Użytkownik: " + username + ", Miejsce: " + seatId);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void closeWindow() {
        Stage stage = (Stage) reservationListView.getScene().getWindow();
        stage.close();
    }
}
