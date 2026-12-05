package Machines.Core;

import java.util.List;

public interface Machine {
    String getName();

    List<MachineCommand> getCommands();

    CommandOutput executeCommand(MachineCommand command);
}
