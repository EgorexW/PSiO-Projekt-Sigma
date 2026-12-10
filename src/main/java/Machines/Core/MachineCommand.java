package Machines.Core;

import java.util.EnumSet;

public interface MachineCommand {
    String getName();

    EnumSet<CommandFlags> getFlags();
}
