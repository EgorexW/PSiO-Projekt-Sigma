package GUI;

import Machines.Core.Machine;
import Machines.Core.MachineCommand;
import Machines.Helpers.MachineHelpers;
import Simulation.SimulationThread;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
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
    private Label commandStatusLabel;

    @FXML
    public Button executeCommandButton;

    @FXML
    public Button addMachineButton;

    @FXML
    public void handleExecuteCommand() {
        commandStatusLabel.setText(String.valueOf(SimulationThread.getInstance().getChosenMachine().executeCommand(SimulationThread.getInstance().getChosenCommand()).tryGetValue()));
    }

    @FXML
    public void handleAddMachineButton() {
        // TODO: Dodawanie różnych maszyn, a nie klonowanie (Klonowanie dodane roboczo)
        SimulationThread.getFarm().getMachinesManager().addMachine(SimulationThread.getInstance().getChosenMachine());
        SimulationThread.getInstance().publishStateSnapshot();
    }

    @FXML
    public void initialize() {
        /**
         * Następne dwie instrukcje mają na celu przekazać funkcje, które nadpisują ListViews.
         * Jak wykonamy .accept() z kodu z klasy SimulatorThread, to za pomocą Platform.runLater()
         * dodamy "odświeżenie elementów w liście" do kolejki.
         * */
        SimulationThread.getInstance().setMachinesConsumer(snapshot ->
                Platform.runLater(() -> machinesListView.getItems().setAll(MachineHelpers.listToString(snapshot))));

        SimulationThread.getInstance().setCommandsConsumer(snapshot ->
                Platform.runLater(() -> commandsListView.getItems().setAll(MachineHelpers.listToString(snapshot))));

        /**
         * Następne dwie instrukcje obsługują listener. Po zmianie wybranego elementu w liście
         * sprawdzamy, czy ten element, na który zmieniliśmy istnieje. Jeśli tak, to wybieramy
         * maszynę/komendę z odpowiednią nazwą i ustawiamy w SimulationThread tę komendę/maszynę
         * jako aktywną.
         * */
        machinesListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                Machine chosenMachine = SimulationThread.getFarm().getMachinesManager().getMachines().stream()
                        .filter(m -> newVal.equals(m.getName())) // Filtrujemy maszyny z ta nazwą
                        .findFirst() // Optional, jeśli nic nie pasowało
                        .orElse(null); // Obsługa tego optionala
                SimulationThread.getInstance().setChosenMachine(chosenMachine);
            }
        });

        commandsListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                MachineCommand chosenCommand = SimulationThread.getInstance().getChosenMachine().getCommands().stream()
                        .filter(m -> newVal.equals(m.getName()))
                        .findFirst()
                        .orElse(null);
                SimulationThread.getInstance().setChosenCommand(chosenCommand);
            }
        });
    }
}