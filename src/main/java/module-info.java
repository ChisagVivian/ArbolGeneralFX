module ec.edu.espoch.arbolgeneral {
    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.arbolgeneral to javafx.fxml;
    exports ec.edu.espoch.arbolgeneral;
}
