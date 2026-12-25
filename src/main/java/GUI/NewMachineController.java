package GUI;

import Machines.Content.Plow.Plow;
import Machines.Content.Seeder.Seeder;
import Machines.Content.Tractor.Tractor;
import Machines.Content.WeatherStation.WeatherStation;
import Machines.Core.Machine;
import Simulation.SimulationThread;
import com.sun.source.doctree.SummaryTree;
import io.github.classgraph.ClassGraph;
import io.github.classgraph.ScanResult;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionModel;

import java.util.ArrayList;
import java.util.List;

public class NewMachineController {
    private final List<Class<?>> machines = new ArrayList<>();

    @FXML
    private Label titleLabel;

    @FXML
    private ListView<String> machinesListView;

    @FXML
    public Button purchaseMachineButton;

    @FXML
    public void executePurchaseMachine() {
        SelectionModel<?> selectedMachineNameModel = machinesListView.getSelectionModel();
        if (selectedMachineNameModel.getSelectedItem() == null)
            return;

        Class<?> machineClass = machines.get(selectedMachineNameModel.getSelectedIndex());
        boolean requiresFuelArg = (!machineClass.getSimpleName().equals("WeatherStation"));

        try {
            Machine machine = requiresFuelArg
                    ? (Machine) machineClass.getDeclaredConstructor(String.class, float.class).newInstance(selectedMachineNameModel.getSelectedItem().toString(), 1.0f)
                    : (Machine) machineClass.getDeclaredConstructor(String.class).newInstance(selectedMachineNameModel.getSelectedItem().toString());

            SimulationThread.getFarm().getMachinesManager().addMachine(machine);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SimulationThread.getInstance().publishStateSnapshot();
        }
    }

    @FXML
    public void initialize() {
        machines.add(Plow.class);
        machines.add(Seeder.class);
        machines.add(Tractor.class);
        machines.add(WeatherStation.class);

        for(Class<?> machineName : machines) {
            machinesListView.getItems().add(machineName.getSimpleName());
        }
    }
}
