module app.kotb {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens app.kotb to javafx.fxml;
    exports app.kotb;
}
