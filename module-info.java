module com.relojmarcador.futurotech {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    opens com.relojmarcador.futurotech to javafx.fxml, java.sql;
    exports com.relojmarcador.futurotech;
}
