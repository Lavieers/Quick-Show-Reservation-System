package pl.kul.quick_show_reservation_system.utils;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import pl.kul.quick_show_reservation_system.controller.SeatingController;

import java.util.logging.Level;
import java.util.logging.Logger;

public class SceneChanger {
    private static final Logger LOGGER = Logger.getLogger(SceneChanger.class.getName());

    public static void changeScene(ActionEvent event, String fxmlFile, boolean isTheatreScene) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Parent root = FXMLLoader.load(SceneChanger.class.getResource(fxmlFile));

            Scene scene = isTheatreScene
                    ? new Scene(root, 1200, 800)
                    : new Scene(root, 500, 400);

            if (isTheatreScene) {
                stage.setFullScreen(true);
            } else {
                stage.setFullScreen(false);
            }

            stage.setScene(scene);
            stage.show();

            Platform.runLater(() -> StageUtils.centerStage(stage));

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error changing scene", e);
        }

    }
    private static SeatingController seatingController;

    public static void setSeatingController(SeatingController controller) {
        seatingController = controller;
    }

    public static SeatingController getSeatingController() {
        return seatingController;
    }

}
