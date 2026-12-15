package Machines.Basic;

import Machines.Core.CommandFlags;
import Machines.Core.CommandOutput;
import Machines.Core.MachineCommand;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import java.util.function.Supplier;

public class BasicCommand implements MachineCommand {
    String name;
    EnumSet<CommandFlags> flags;
    Supplier<CommandOutput> func;

    public BasicCommand(String name, EnumSet<CommandFlags> flags, Supplier<CommandOutput> func) {
        this.name = name;
        this.flags = flags;
        this.func = func;
    }

    public BasicCommand(String name, Supplier<CommandOutput> func) {
        this(name, EnumSet.noneOf(CommandFlags.class), func);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Set<CommandFlags> getFlags() {
        return Collections.unmodifiableSet(flags);
    }

    public CommandOutput execute() {
        return func.get();
    }
}
