package pl.kul.quick_show_reservation_system;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import pl.kul.quick_show_reservation_system.utils.StageUtils;

public class HelloApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/pl.kul.quick_show_reservation_system.view/startscreen.fxml"));
        primaryStage.setTitle("Quick Show Reservation System");
        Image icon = new Image(getClass().getResourceAsStream("/images/logo_apki.png"));
        primaryStage.getIcons().add(icon);
        primaryStage.setScene(new Scene(root, 500, 400));
        primaryStage.show();
        StageUtils.centerStage(primaryStage);
    }
    public static void main(String[] args) {
        launch(args);
    }
}
