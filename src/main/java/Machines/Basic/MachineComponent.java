package Machines.Basic;

import Machines.Core.MachineCommand;

import java.io.Serializable;
import java.util.List;

public interface MachineComponent extends Serializable {
    public List<BasicCommand> getCommands();
}
