package Machines.Basic;

import Machines.Core.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.function.Supplier;

public abstract class BasicMachine implements Machine {
    private final String name;
    protected final List<BasicCommand> commands = new ArrayList<>();

    protected BasicMachine(String name) {
        this.name = name;
    }

    @Override
    public List<MachineCommand> getCommands() {
        return Collections.unmodifiableList(commands);
    }


    protected void addCommand(String name, EnumSet<CommandFlags> flags, Supplier<CommandOutput> command) {
        commands.add(new BasicCommand(name, flags, command));
    }
    protected void addCommand(String name, Supplier<CommandOutput> command) {
        addCommand(name, EnumSet.noneOf(CommandFlags.class), command);
    }

    @Override
    public String getName() {
        return getClass().getSimpleName() + ": " + name;
    }

    @Override
    public CommandOutput executeCommand(MachineCommand command) {
        var commandOutput = new CommandOutput();
        // Own commands get run, foreign ones get NotRecognized, and it never throws
        //noinspection SuspiciousMethodCalls
        if (!commands.contains(command)) {
            commandOutput.errors = EnumSet.of(CommandErrors.NotRecognized);
            return commandOutput;
        }
        var basicCommand = (BasicCommand)command;
        return basicCommand.execute();
    }
}
