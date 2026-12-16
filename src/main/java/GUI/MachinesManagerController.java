package GUI;

import Machines.Helpers.MachineHelpers;
import Simulation.SimulationThread;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.util.ArrayList;
import java.util.List;

public class MachinesManagerController {
    @FXML
    private Label titleLabel;

    @FXML
    private ListView<String> machinesListView;

    @FXML
    private ListView<String> commandsListView;

    @FXML
    public void handleExecuteCommand() {
        System.out.println("executecommands");
    }

    @FXML
    public void initialize() {
        SimulationThread.getInstance().setMachinesConsumer(snapshot ->
                Platform.runLater(() -> machinesListView.getItems().setAll(MachineHelpers.listMachinesToString(SimulationThread.farm.getMachinesManager().getMachines()))));
    }
}