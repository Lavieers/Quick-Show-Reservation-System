package pl.kul.quick_show_reservation_system.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import pl.kul.quick_show_reservation_system.repertuar.TheaterRepertoire;
import pl.kul.quick_show_reservation_system.utils.Dialogs;
import pl.kul.quick_show_reservation_system.utils.SceneChanger;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DashboardController {

    @FXML
    private Button repertuarButton;
    @FXML
    private Button reserveSpotButton;
    @FXML
    private Button checkReservationButton;
    @FXML
    private Button checkBalanceButton;

    @FXML
    private void Info(ActionEvent event) {
        try {
            Stage stage = new Stage();
            stage.setTitle("Informacje");

            VBox layout = new VBox();
            layout.setSpacing(15);
            layout.setAlignment(javafx.geometry.Pos.TOP_CENTER);
            layout.setStyle("-fx-background-color: #f0f8ff; -fx-padding: 20px;");

            Label titleLabel = new Label("Nasz najpopularniejszy spektakl: Zlodzieje gwiazd");
            titleLabel.setStyle("-fx-font-family: 'MV Boli'; -fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #2E86C1;");

            Label descriptionLabel = new Label("Złodzieje gwiazd to spektakl o tajemniczych postaciach, "
                    + "które kradną światła z nieba, by stać się gwiazdami wśród ludzi. "
                    + "Wzruszająca opowieść o dążeniu do marzeń i cenie, jaką trzeba za nie zapłacić.");
            descriptionLabel.setStyle("-fx-font-family: 'Comic Sans MS'; -fx-font-size: 14px; -fx-text-fill: #555555;");
            descriptionLabel.setWrapText(true);
            descriptionLabel.setMaxWidth(550);

            Label actorsTitle = new Label("Najlepsi Aktorzy:");
            actorsTitle.setStyle("-fx-font-family: 'MV Boli'; -fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #2E86C1;");

            VBox actorsList = new VBox();
            actorsList.setSpacing(10);
            actorsList.setAlignment(javafx.geometry.Pos.CENTER);

            Label actor1 = new Label("Jan Kowalski");
            actor1.setStyle("-fx-font-family: 'Comic Sans MS'; -fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #555555;");
            Label actor1Description = new Label("Uznany aktor teatralny, który zyskał popularność dzięki roli w "
                    + "spektaklu 'Cisza w teatrze'. Jego umiejętność oddania emocji na scenie nie ma sobie równych.");
            actor1Description.setStyle("-fx-font-family: 'Comic Sans MS'; -fx-font-size: 14px; -fx-text-fill: #555555;");
            actor1Description.setWrapText(true);
            actor1Description.setMaxWidth(550);

            Label actor2 = new Label("Anna Nowak");
            actor2.setStyle("-fx-font-family: 'Comic Sans MS'; -fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #555555;");
            Label actor2Description = new Label("Wschodząca gwiazda teatru. Zadziwia swoją wszechstronnością, "
                    + "potrafi grać zarówno w dramatach, jak i w komediach.");
            actor2Description.setStyle("-fx-font-family: 'Comic Sans MS'; -fx-font-size: 14px; -fx-text-fill: #555555;");
            actor2Description.setWrapText(true);
            actor2Description.setMaxWidth(550);

            Label actor3 = new Label("Piotr Zieliński");
            actor3.setStyle("-fx-font-family: 'Comic Sans MS'; -fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #555555;");
            Label actor3Description = new Label("Mistrz sztuki teatralnej, który swoją charyzmą "
                    + "potrafi poruszyć najtwardsze serca. Jego występy na scenie są niezapomniane.");
            actor3Description.setStyle("-fx-font-family: 'Comic Sans MS'; -fx-font-size: 14px; -fx-text-fill: #555555;");
            actor3Description.setWrapText(true);
            actor3Description.setMaxWidth(550);

            Label historyTitle = new Label("Historia naszego Teatru:");
            historyTitle.setStyle("-fx-font-family: 'MV Boli'; -fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #2E86C1;");

            Label historyText = new Label("Nasz teatr powstał w wyniku wielkiej tragedii. Po śmierci właściciela "
                    + "starego kina, jego córka, Maria Kowalska, postanowiła spełnić marzenie ojca o stworzeniu miejsca, "
                    + "gdzie sztuka będzie łączyć ludzi w niezapomniane emocje. Dzięki jej determinacji, dziś nasz teatr "
                    + "jest jednym z najbardziej cenionych w kraju, oferującym najlepsze spektakle i przyciągającym artystów z całego świata.");
            historyText.setStyle("-fx-font-family: 'Comic Sans MS'; -fx-font-size: 14px; -fx-text-fill: #555555;");
            historyText.setWrapText(true);
            historyText.setMaxWidth(550);

            Button closeButton = new Button("Powrót");
            closeButton.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white; -fx-font-size: 14px; "
                    + "-fx-padding: 10px; -fx-font-family: 'Arial';");
            closeButton.setOnAction(e -> stage.close());

            closeButton.setOnMouseEntered(e -> closeButton.setStyle("-fx-background-color: #C0392B; -fx-text-fill: white; -fx-font-size: 14px; "
                    + "-fx-padding: 10px; -fx-font-family: 'Arial';"));
            closeButton.setOnMouseExited(e -> closeButton.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white; -fx-font-size: 14px; "
                    + "-fx-padding: 10px; -fx-font-family: 'Arial';"));

            layout.getChildren().addAll(titleLabel, descriptionLabel, actorsTitle, actorsList, historyTitle, historyText, closeButton);

            actorsList.getChildren().addAll(actor1, actor1Description, actor2, actor2Description, actor3, actor3Description);

            VBox.setMargin(closeButton, new javafx.geometry.Insets(20, 0, 0, 0));

            Scene scene = new Scene(layout, 800, 750);
            stage.setScene(scene);

            Image icon = new Image(getClass().getResourceAsStream("/images/logo_apki.png"));
            stage.getIcons().add(icon);

            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleReserveSpot(ActionEvent event) {
        SceneChanger.changeScene(event, "/pl.kul.quick_show_reservation_system.view/theater_seating.fxml", false);
    }

    @FXML
    private void handleShowRepertuar(ActionEvent event) {
        try {
            Stage stage = new Stage();
            TheaterRepertoire repertoireApp = new TheaterRepertoire();
            repertoireApp.start(stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void checkReservationStatus(ActionEvent event) {
        try {
            Stage stage = new Stage();
            stage.setTitle("Dostępne Rezerwacje");

            // Dodanie ikony do okna
            stage.getIcons().add(new Image("file:target/classes/images/logo_apki.png"));

            VBox mainLayout = new VBox();
            mainLayout.setSpacing(15);
            mainLayout.setAlignment(javafx.geometry.Pos.CENTER);
            mainLayout.setStyle("-fx-padding: 20px; -fx-background-color: #f9f9f9;");

            Label header = new Label("Dostępne Rezerwacje");
            header.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2E86C1;");

            VBox reservationsContainer = new VBox();
            reservationsContainer.setSpacing(15);

            boolean hasReservations = loadReservations(reservationsContainer);

            ScrollPane scrollPane = new ScrollPane(reservationsContainer);
            scrollPane.setFitToWidth(true);
            scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            scrollPane.setStyle("""
                -fx-background-color: transparent;
                -fx-border-color: transparent;
                -fx-padding: 10px;
            """);

            if (!hasReservations) {
                Label noReservationsLabel = new Label("Brak rezerwacji.");
                noReservationsLabel.setStyle("-fx-font-size: 16px; -fx-font-style: italic; -fx-text-fill: #555555;");
                mainLayout.getChildren().addAll(header, noReservationsLabel);
            } else {
                mainLayout.getChildren().addAll(header, scrollPane);
            }

            Button backButton = new Button("Powrót");
            backButton.setStyle("""
                -fx-background-color: #2980B9;
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-padding: 10px 20px;
                -fx-border-radius: 5px;
                -fx-background-radius: 5px;
            """);
            backButton.setOnMouseEntered(e -> backButton.setStyle("""
                -fx-background-color: #3498DB;
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-padding: 10px 20px;
                -fx-border-radius: 5px;
                -fx-background-radius: 5px;
            """));
            backButton.setOnMouseExited(e -> backButton.setStyle("""
                -fx-background-color: #2980B9;
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-padding: 10px 20px;
                -fx-border-radius: 5px;
                -fx-background-radius: 5px;
            """));
            backButton.setOnAction(e -> stage.close());
            mainLayout.getChildren().add(backButton);

            Scene scene = new Scene(mainLayout, 600, 400);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean loadReservations(VBox reservationsContainer) {
        boolean hasReservations = false;
        String loggedInUser = LoginController.getLoggedInUsername();

        try (BufferedReader reader = new BufferedReader(new FileReader("database/reservations.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length >= 2 && parts[0].equals(loggedInUser)) {
                    hasReservations = true;
                    HBox reservationBox = createReservationBox(parts[1], reservationsContainer);
                    reservationsContainer.getChildren().add(reservationBox);
                }
            }
        } catch (IOException e) {
            Dialogs.showErrorDialog("Błąd", "Nie udało się załadować rezerwacji.", e.getMessage());
        }
        return hasReservations;
    }

    private HBox createReservationBox(String seatId, VBox reservationsContainer) {
        HBox reservationBox = new HBox();
        reservationBox.setSpacing(15);
        reservationBox.setStyle("""
            -fx-background-color: #ffffff;
            -fx-border-color: #dcdcdc;
            -fx-border-radius: 10px;
            -fx-background-radius: 10px;
            -fx-padding: 15px;
        """);

        String[] seatParts = seatId.split("-");
        String category = seatParts[0];
        String column = seatParts[1];
        String row = seatParts[2];

        Label reservationLabel = new Label("Miejsce: " + column + ", Rząd: " + row + ", Strefa: " + category);
        reservationLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #2E86C1;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button deleteButton = new Button("Usuń");
        deleteButton.setStyle("""
            -fx-background-color: #E74C3C;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 5px 10px;
        """);

        deleteButton.setOnMouseEntered(e -> deleteButton.setStyle("""
            -fx-background-color: #C0392B;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 5px 10px;
        """));
        deleteButton.setOnMouseExited(e -> deleteButton.setStyle("""
            -fx-background-color: #E74C3C;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 5px 10px;
        """));

        deleteButton.setOnAction(event -> handleDeleteReservation(seatId, reservationsContainer, reservationBox));

        reservationBox.getChildren().addAll(reservationLabel, spacer, deleteButton);
        return reservationBox;
    }


    private void handleDeleteReservation(String seatId, VBox reservationsContainer, HBox reservationBox) {
        String loggedInUser = LoginController.getLoggedInUsername();

        try {
            List<String> updatedReservations = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new FileReader("database/reservations.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.equals(loggedInUser + ";" + seatId)) {
                        updatedReservations.add(line);
                    }
                }
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("database/reservations.txt"))) {
                for (String reservation : updatedReservations) {
                    writer.write(reservation);
                    writer.newLine();
                }
            }

            reservationsContainer.getChildren().remove(reservationBox);
            unlockSeat(seatId);

            // Tworzenie okna dialogowego z ikoną
            Stage dialogStage = new Stage();
            dialogStage.setTitle("Sukces");
            dialogStage.getIcons().add(new Image("file:target/classes/images/logo_apki.png"));

            VBox dialogLayout = new VBox();
            dialogLayout.setSpacing(10);
            dialogLayout.setAlignment(javafx.geometry.Pos.CENTER);
            dialogLayout.setStyle("-fx-padding: 20;");

            Label messageLabel = new Label("Rezerwacja została usunięta.");
            messageLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #333333;");

            Button okButton = new Button("OK");
            okButton.setStyle("""
            -fx-background-color: #2980B9;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 10px 20px;
            -fx-border-radius: 5px;
            -fx-background-radius: 5px;
        """);
            okButton.setOnMouseEntered(e -> okButton.setStyle("""
            -fx-background-color: #3498DB;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 10px 20px;
            -fx-border-radius: 5px;
            -fx-background-radius: 5px;
        """));
            okButton.setOnMouseExited(e -> okButton.setStyle("""
            -fx-background-color: #2980B9;
            -fx-text-fill: white;
            -fx-font-size: 14px;
            -fx-padding: 10px 20px;
            -fx-border-radius: 5px;
            -fx-background-radius: 5px;
        """));
            okButton.setOnAction(e -> dialogStage.close());

            dialogLayout.getChildren().addAll(messageLabel, okButton);

            Scene dialogScene = new Scene(dialogLayout, 300, 150);
            dialogStage.setScene(dialogScene);
            dialogStage.showAndWait();
        } catch (IOException e) {
            Dialogs.showErrorDialog("Błąd", "Nie udało się usunąć rezerwacji.", e.getMessage());
        }
    }

    private void unlockSeat(String seatId) {
        String[] seatParts = seatId.split("-");
        if (seatParts.length == 3) {
            String category = seatParts[0];
            int column = Integer.parseInt(seatParts[1]);
            int row = Integer.parseInt(seatParts[2]);

            SeatingController seatingController = new SeatingController();
            seatingController.unlockSeat(category, row, column);
        }
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        LoginController.setLoggedInUsername(null);
        SceneChanger.changeScene(event, "/pl.kul.quick_show_reservation_system.view/login.fxml", false);
    }
}