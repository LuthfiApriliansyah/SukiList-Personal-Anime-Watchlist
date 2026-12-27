module com.sukilist.sukilistpersonalanimewatchlist {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires eu.hansolo.tilesfx;

    opens com.sukilist.sukilistpersonalanimewatchlist to javafx.fxml;
    exports com.sukilist.sukilistpersonalanimewatchlist;
}