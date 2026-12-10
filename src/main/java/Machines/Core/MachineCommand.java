package Machines.Core;

import java.util.EnumSet;
import java.util.Set;

public interface MachineCommand {
    String getName();

    Set<CommandFlags> getFlags();
}
