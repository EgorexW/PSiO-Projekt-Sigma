package Machines.Content.Basic;

import Machines.Core.CommandType;
import Machines.Core.MachineCommand;

public abstract class GetCommand extends BasicCommand {
    @Override
    public CommandType getType() {
        return CommandType.Get;
    }
}
