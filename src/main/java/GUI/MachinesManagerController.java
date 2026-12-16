package GUI;

import Machines.Core.Machine;
import Machines.Core.MachineCommand;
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

    }

    @FXML
    public void initialize() {
        SimulationThread.getInstance().setMachinesConsumer(snapshot ->
                Platform.runLater(() -> machinesListView.getItems().setAll(MachineHelpers.listToString(SimulationThread.farm.getMachinesManager().getMachines()))));

        machinesListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                Machine chosenMachine = SimulationThread.farm.getMachinesManager().getMachines().stream()
                        .filter(m -> newVal.equals(m.getName()))
                        .findFirst()
                        .orElse(null);
                SimulationThread.getInstance().setChosenMachine(chosenMachine);
            }
        });

        SimulationThread.getInstance().setCommandsConsumer(snapshot ->
                Platform.runLater(() -> commandsListView.getItems().setAll(MachineHelpers.listToString(snapshot))));

        commandsListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                MachineCommand chosenCommand = SimulationThread.getInstance().getChosenMachine().getCommands().stream()
                        .filter(m -> newVal.equals(m.getName()))
                        .findFirst()
                        .orElse(null);
                System.out.println(chosenCommand.getName());
//                SimulationThread.getInstance().getChosenMachine().executeCommand(chosenCommand);
            }
        });
    }
}