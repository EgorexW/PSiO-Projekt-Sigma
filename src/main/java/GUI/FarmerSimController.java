package GUI;

import Simulation.MachinesThread;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class FarmerSimController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onManageMachinesClick() {
        MachinesThread machinesThread = MachinesThread.getInstance();
        machinesThread.start();
    }
}