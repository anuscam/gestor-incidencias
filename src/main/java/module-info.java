module giuisst {
    requires javafx.controls;
    requires javafx.fxml;

    opens giuisst to javafx.fxml;
    exports giuisst;
}
