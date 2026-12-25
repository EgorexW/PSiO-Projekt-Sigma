package Machines.Core;

import Others.Nameable;

import java.io.Serializable;
import java.util.List;

public interface Machine extends Nameable, Serializable {
    String getName();

    List<MachineCommand> getCommands();

    CommandOutput executeCommand(MachineCommand command);

    default void init() {

    }
}
