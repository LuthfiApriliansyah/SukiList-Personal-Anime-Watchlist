module com.sukilist.watchlist {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires eu.hansolo.tilesfx;

    opens com.sukilist.watchlist to javafx.fxml;
    exports com.sukilist.watchlist;
    exports com.sukilist.watchlist.controller;
    opens com.sukilist.watchlist.controller to javafx.fxml;
}