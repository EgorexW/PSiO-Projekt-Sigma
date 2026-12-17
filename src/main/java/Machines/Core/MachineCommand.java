package Machines.Core;

import Others.Nameable;

import java.util.Set;

public interface MachineCommand extends Nameable {
    String getName();

    Set<CommandFlags> getFlags();
}
