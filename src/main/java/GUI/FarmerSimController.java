package GUI;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class FarmerSimController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Witaj w aplikacji JavaFX!");
    }
}