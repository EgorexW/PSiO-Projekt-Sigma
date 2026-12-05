package Machines;

import java.util.ArrayList;
import java.util.List;

public class MachinesManager {
    List<Machine> machines = new ArrayList<>();

    MachinesManager() {
        machines = new ArrayList<>();
    }
    public void addMachine(Machine machine) {
        machines.add(machine);
    }

    public List<Machine> getMachines() {
        return machines;
    }
}
