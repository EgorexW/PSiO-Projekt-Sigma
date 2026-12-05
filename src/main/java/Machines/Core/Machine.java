package Machines.Core;

import java.util.List;

public interface Machine {
    public String getName();

    public List<MachineCommand> getCommands();

    public CommandOutput executeCommand(MachineCommand command);
}
