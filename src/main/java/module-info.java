module com.example.americanlifesim {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens com.example.americanlifesim to javafx.fxml;
    exports com.example.americanlifesim;
    exports DontLookInHere;
    opens DontLookInHere to javafx.fxml;
}