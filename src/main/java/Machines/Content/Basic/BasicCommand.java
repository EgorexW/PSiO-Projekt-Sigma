package Machines.Content.Basic;

import Machines.Core.CommandOutput;
import Machines.Core.CommandType;
import Machines.Core.MachineCommand;

public abstract class BasicCommand implements MachineCommand {
    @Override
    public String getName() {
        return getClass().getSimpleName();
    }

    public abstract CommandOutput execute();
}
