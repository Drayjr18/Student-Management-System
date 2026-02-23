module com.evans.smsplus {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.evans.smsplus.ui to javafx.fxml;
    exports com.evans.smsplus;
}