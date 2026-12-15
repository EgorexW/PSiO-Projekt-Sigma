package Machines.Basic;

import java.io.Serializable;
import java.util.List;

public interface MachineComponent extends Serializable {
    List<BasicCommand> getCommands();
}
