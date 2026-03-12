module lt.viko.eif.kskrebe.server {
    requires javafx.controls;
    requires javafx.fxml;


    opens lt.viko.eif.kskrebe.server to javafx.fxml;
    exports lt.viko.eif.kskrebe.server;
}