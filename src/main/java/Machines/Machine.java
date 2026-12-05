package Machines;

import java.util.List;

public interface Machine {
    public String getName();

    public List<MachineCommand> getCommands();

    public void useCommand(MachineCommand command);
}
