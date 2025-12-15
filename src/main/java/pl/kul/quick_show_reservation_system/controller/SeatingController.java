package pl.kul.quick_show_reservation_system.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import pl.kul.quick_show_reservation_system.utils.SceneChanger;

import java.io.*;
import java.util.Optional;

public class SeatingController {

    @FXML
    private GridPane mainHall;
    @FXML
    private GridPane vip;
    @FXML
    private GridPane balcony;

    @FXML
    private void myAccount(ActionEvent event) {
        try {
            SceneChanger.changeScene(event, "/pl.kul.quick_show_reservation_system.view/dashboard.fxml", false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        Platform.runLater(() -> {
            Stage currentStage = (Stage) mainHall.getScene().getWindow();
            currentStage.setMinWidth(1100);
            currentStage.setMinHeight(700);
        });

        setupSeatSelectionHandlers();
        loadReservedSeats();
    }

    private void setupSeatSelectionHandlers() {
        if (mainHall != null) setupGridHandlers(mainHall, "STANDARD");
        if (vip != null) setupGridHandlers(vip, "VIP");
        if (balcony != null) setupGridHandlers(balcony, "BALCONY");
    }

    private void setupGridHandlers(GridPane grid, String category) {
        for (Node node : grid.getChildren()) {
            if (node instanceof Button seatButton) {
                seatButton.setOnAction(event -> handleSeatSelection(event, category));
            }
        }
    }

    private void handleSeatSelection(ActionEvent event, String category) {
        Button clickedSeat = (Button) event.getSource();
        int row = GridPane.getRowIndex(clickedSeat) != null ? GridPane.getRowIndex(clickedSeat) + 1 : 1;
        int column = GridPane.getColumnIndex(clickedSeat) != null ? GridPane.getColumnIndex(clickedSeat) : 1;

        String seatId = category + "-" + column + "-" + row;
        double price = determinePrice(category);

        Alert confirmationAlert = new Alert(
                Alert.AlertType.CONFIRMATION,
                "Wybrałeś miejsce " + category + " w rzędzie: " + row + ", numer: " + column + "\nCena: " + price + " PLN\n\nCzy potwierdzasz rezerwację?",
                ButtonType.OK,
                ButtonType.CANCEL
        );
        confirmationAlert.setTitle("Potwierdzenie rezerwacji");

        Optional<ButtonType> result = confirmationAlert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            clickedSeat.setDisable(true);
            clickedSeat.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-opacity: 0.8;");
            saveReservationToFile(seatId);
        }
    }

    private void saveReservationToFile(String seatId) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("database/reservations.txt", true))) {
            String username = LoginController.getLoggedInUsername();
            writer.write(username + ";" + seatId);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private double determinePrice(String category) {
        return switch (category) {
            case "STANDARD" -> 60.0;
            case "VIP" -> 100.0;
            case "BALCONY" -> 50.0;
            default -> 0.0;
        };
    }

    private void loadReservedSeats() {
        try (BufferedReader reader = new BufferedReader(new FileReader("database/reservations.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length < 2) continue;

                String reservedSeatId = parts[1];
                String[] seatParts = reservedSeatId.split("-");
                if (seatParts.length != 3) continue;

                String category = seatParts[0];
                int column = Integer.parseInt(seatParts[1]);
                int row = Integer.parseInt(seatParts[2]);

                markSeatAsReserved(category, row, column);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void markSeatAsReserved(String category, int row, int column) {
        switch (category) {
            case "STANDARD" -> markGridSeatAsReserved(mainHall, row - 1, column - 1);
            case "VIP" -> markGridSeatAsReserved(vip, row - 1, column - 1);
            case "BALCONY" -> markGridSeatAsReserved(balcony, row - 1, column - 1);
        }
    }

    private void markGridSeatAsReserved(GridPane grid, int row, int column) {
        if (grid == null) return;

        for (Node node : grid.getChildren()) {
            if (node instanceof Button seatButton) {
                Integer buttonRow = GridPane.getRowIndex(seatButton);
                Integer buttonColumn = GridPane.getColumnIndex(seatButton);

                if (buttonRow != null && buttonColumn != null
                        && buttonRow == row
                        && buttonColumn == column) {
                    seatButton.setDisable(true);
                    seatButton.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-opacity: 0.8;");
                    break;
                }
            }
        }
    }

    public void unlockSeat(String category, int row, int column) {
        GridPane targetGrid = switch (category) {
            case "STANDARD" -> mainHall;
            case "VIP" -> vip;
            case "BALCONY" -> balcony;
            default -> throw new IllegalArgumentException("Nieznana kategoria: " + category);
        };

        if (targetGrid != null) {
            for (Node node : targetGrid.getChildren()) {
                if (node instanceof Button seatButton) {
                    Integer buttonRow = GridPane.getRowIndex(seatButton);
                    Integer buttonColumn = GridPane.getColumnIndex(seatButton);

                    if (buttonRow != null && buttonColumn != null && buttonRow == row - 1 && buttonColumn == column - 1) {
                        seatButton.setDisable(false);
                        seatButton.setStyle("-fx-background-color: green; -fx-text-fill: white;");
                        break;
                    }
                }
            }
        }
    }
}
