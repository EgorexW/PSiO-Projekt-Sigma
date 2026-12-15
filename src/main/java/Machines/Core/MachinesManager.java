package Machines.Core;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MachinesManager implements Serializable {
    List<Machine> machines;

    public MachinesManager() {
        machines = new ArrayList<>();
    }

    public void addMachine(Machine machine) {
        machine.init();
        machines.add(machine);
    }

    public List<Machine> getMachines() {
        return Collections.unmodifiableList(machines);
    }
}
