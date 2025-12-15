package pl.kul.quick_show_reservation_system.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import java.util.HashMap;
import java.util.Map;

public class TheaterSeatingController {

    @FXML
    private GridPane mainHall;

    @FXML
    private GridPane balcony;

    private final Map<Button, String> seatStatus = new HashMap<>();

    @FXML
    public void initialize() {
        setupSeats(mainHall);
        setupSeats(balcony);
    }

    private void setupSeats(GridPane gridPane) {
        gridPane.getChildren().forEach(node -> {
            if (node instanceof Button) {
                Button seat = (Button) node;
                seatStatus.put(seat, "available");

                seat.setOnAction(event -> handleSeatClick(seat));
            }
        });
    }

    private void handleSeatClick(Button seat) {
        String status = seatStatus.get(seat);

        switch (status) {
            case "available":
                seat.setStyle("-fx-background-color: blue; -fx-text-fill: white;");
                seatStatus.put(seat, "selected");
                break;
            case "selected":
                seat.setStyle("-fx-background-color: green; -fx-text-fill: white;");
                seatStatus.put(seat, "available");
                break;
            case "unavailable":
                break;
        }
    }

    public void markSeatAsUnavailable(Button seat) {
        seat.setStyle("-fx-background-color: red; -fx-text-fill: white;");
        seatStatus.put(seat, "unavailable");
    }

    public void markSeatAsSpecial(Button seat) {
        seat.setStyle("-fx-background-color: yellow; -fx-text-fill: black;");
        seatStatus.put(seat, "special");
    }
}
