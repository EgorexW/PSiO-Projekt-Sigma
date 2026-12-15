package Machines.Core;

import java.io.Serializable;
import java.util.List;

public interface Machine extends Serializable {
    String getName();

    List<MachineCommand> getCommands();

    CommandOutput executeCommand(MachineCommand command);

    default void init() {

    }
}
