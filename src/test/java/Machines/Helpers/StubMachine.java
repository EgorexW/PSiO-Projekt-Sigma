package Machines.Helpers;

import Machines.Basic.BasicCommand;
import Machines.Core.CommandFlags;
import Machines.Core.CommandOutput;
import Machines.Core.Machine;
import Machines.Core.MachineCommand;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

class StubMachine implements Machine {
    private final String name;
    private final List<BasicCommand> commands = new ArrayList<>();

    StubMachine(String name) {
        this.name = name;
    }

    StubMachine with(CommandFlags flag, float value) {
        commands.add(new BasicCommand(flag.name(), EnumSet.of(flag), () -> MachineHelpers.commandOutputOf(value)));
        return this;
    }

    StubMachine withoutValue(CommandFlags flag) {
        commands.add(new BasicCommand(flag.name(), EnumSet.of(flag), CommandOutput::new));
        return this;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public List<MachineCommand> getCommands() {
        return List.copyOf(commands);
    }

    @Override
    public void init() {
    }

    @Override
    public CommandOutput executeCommand(MachineCommand command) {
        return ((BasicCommand) command).execute();
    }
}
