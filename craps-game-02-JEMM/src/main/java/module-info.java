module com.example.crapsgame02jemm {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.crapsgame02jemm to javafx.fxml;
    exports com.example.crapsgame02jemm;
}