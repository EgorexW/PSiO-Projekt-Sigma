package Machines.Content.Basic;

import Machines.Core.CommandOutput;
import Machines.Core.CommandValidation;
import Machines.Core.Machine;
import Machines.Core.MachineCommand;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public abstract class BasicMachine implements Machine {
    private final String name;
    protected final List<BasicCommand> commands = new ArrayList<>();


    @Override
    public List<MachineCommand> getCommands() {
        return List.of();
    }

    @Override
    public String getName() {
        return getClass().getSimpleName() + ": " + name;
    }

    protected BasicMachine(String name) {
        this.name = name;
    }
    @Override
    public CommandOutput executeCommand(MachineCommand command) {
        var commandOutput = new CommandOutput();
        if (!commands.contains(command)) {
            commandOutput.validation = EnumSet.of(CommandValidation.NotRecognized);
            return commandOutput;
        }
        var basicCommand =  (BasicCommand)command;
        return basicCommand.execute();
    }
}
