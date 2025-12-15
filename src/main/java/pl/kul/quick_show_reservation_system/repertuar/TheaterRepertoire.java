package pl.kul.quick_show_reservation_system.repertuar;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TheaterRepertoire extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        TableView<Spectacle> table = new TableView<>();

        table.setFixedCellSize(24);

        TableColumn<Spectacle, String> titleColumn = new TableColumn<>("Tytuł");
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        titleColumn.setPrefWidth(150);

        TableColumn<Spectacle, String> dateColumn = new TableColumn<>("Data");
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        dateColumn.setPrefWidth(90);

        TableColumn<Spectacle, String> timeColumn = new TableColumn<>("Godzina");
        timeColumn.setCellValueFactory(new PropertyValueFactory<>("time"));
        timeColumn.setPrefWidth(70);

        TableColumn<Spectacle, String> directorColumn = new TableColumn<>("Reżyser");
        directorColumn.setCellValueFactory(new PropertyValueFactory<>("director"));
        directorColumn.setPrefWidth(120);

        TableColumn<Spectacle, String> durationColumn = new TableColumn<>("Czas trwania");
        durationColumn.setCellValueFactory(new PropertyValueFactory<>("duration"));
        durationColumn.setPrefWidth(100);

        TableColumn<Spectacle, String> descriptionColumn = new TableColumn<>("Opis");
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));
        descriptionColumn.setPrefWidth(600);

        table.getColumns().addAll(
                titleColumn,
                dateColumn,
                timeColumn,
                directorColumn,
                durationColumn,
                descriptionColumn
        );


        table.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

        ObservableList<Spectacle> data = FXCollections.observableArrayList(
                new Spectacle("Cienie Przeszłości", "15 lutego 2025", "18:00",
                        "Anna Kowalska", "2h 15min",
                        "Poruszający dramat o rodzinnych tajemnicach odkrywanych przez trzy pokolenia."),
                new Spectacle("Miłość w Pięciu Aktach", "17 lutego 2025", "20:00",
                        "Michał Nowak", "1h 45min",
                        "Romantyczna komedia ukazująca różne oblicza miłości, pełna humoru i wzruszeń."),
                new Spectacle("Maskarada w Wenecji", "18 lutego 2025", "19:30",
                        "Katarzyna Zielińska", "2h 30min",
                        "Barwna opowieść o miłości, zdradzie i intrygach podczas karnawału w Wenecji."),
                new Spectacle("Złodzieje Gwiazd", "28 stycznia 2025", "18:00",
                        "Piotr Wiśniewski", "2h",
                        "Fantastyczna opowieść o grupie przyjaciół, którzy próbują odzyskać skradzione gwiazdy z nieba."),
                new Spectacle("Ostatni Taniec", "22 lutego 2025", "21:00",
                        "Maria Sobczak", "2h 15min",
                        "Mroczny thriller o tajemniczych wydarzeniach w małej miejscowości, które mają miejsce podczas balu.")
        );
        table.setItems(data);

        int rowCount = data.size();
        double rowHeight = table.getFixedCellSize();
        double headerHeight = 28;
        double tableBorder = 2;
        double totalHeight = rowCount * rowHeight + headerHeight + tableBorder;
        table.setPrefHeight(totalHeight);


        Label infoLabel = new Label("Uwaga: Bilety można rezerwować WYŁĄCZNIE od dnia poprzedzającego spektakl!");
        infoLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold; -fx-font-size: 14;");

        HBox labelBox = new HBox(infoLabel);
        labelBox.setAlignment(Pos.CENTER);
        VBox root = new VBox(5, table, labelBox);


        double windowWidth = 1200;
        double windowHeight = totalHeight + 60;

        Scene scene = new Scene(root, windowWidth, windowHeight);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Repertuar Teatru");
        Image icon = new Image(getClass().getResourceAsStream("/images/logo_apki.png"));
        primaryStage.getIcons().add(icon);
        primaryStage.show();
    }
}
