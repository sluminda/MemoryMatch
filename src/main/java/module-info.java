module com.project.memorymatch {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.project.memorymatch to javafx.fxml;
    exports com.project.memorymatch;
}