package Machines.Core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MachinesManager {
    List<Machine> machines = new ArrayList<>();

    public MachinesManager() {
        machines = new ArrayList<>();
    }
    public void addMachine(Machine machine) {
        machines.add(machine);
    }

    public List<Machine> getMachines() {
        return Collections.unmodifiableList(machines);
    }
}
