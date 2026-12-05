package Machines.Content.Basic;

import Machines.Core.CommandOutput;
import Machines.Core.MachineCommand;

import java.util.function.Supplier;

public class BasicCommand implements MachineCommand {
    String name;
    Supplier<CommandOutput> func;

    public BasicCommand(String name, Supplier<CommandOutput> func) {
        this.name = name;
        this.func = func;
    }

    @Override
    public String getName() {
        return name;
    }

    public CommandOutput execute(){
        return func.get();
    }
}
