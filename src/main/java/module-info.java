module pl.kul.quick_show_reservation_system {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires eu.hansolo.tilesfx;
    requires org.apache.pdfbox;
    requires java.logging;

    opens pl.kul.quick_show_reservation_system to javafx.fxml;
    opens pl.kul.quick_show_reservation_system.utils to javafx.fxml;
    exports pl.kul.quick_show_reservation_system;
    exports pl.kul.quick_show_reservation_system.controller;
    opens pl.kul.quick_show_reservation_system.controller to javafx.fxml;
    opens pl.kul.quick_show_reservation_system.repertuar to javafx.base;

}