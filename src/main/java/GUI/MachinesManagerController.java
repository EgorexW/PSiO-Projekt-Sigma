package GUI;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class MachinesManagerController {
    @FXML
    private Label titleLabel;

    @FXML
    private ListView<String> machinesListView;

    @FXML
    private void handleShowMachines() {
        System.out.println("handlemachines");
    }

    @FXML
    public void handleExecuteCommand() {
        System.out.println("executecommands");
    }
}