package Machines.Basic;

import Machines.Core.*;
import Machines.Helpers.MachineHelpers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.function.Supplier;

public abstract class BasicMachine implements Machine {
    private final String name;
    protected final List<BasicCommand> commands = new ArrayList<>();

    protected boolean readyState = true;

    protected BasicMachine(String name) {
        this.name = name;
        addCommand("Get Ready State", EnumSet.of(CommandFlags.ReadyState), this::GetReadyState);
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
        // Own commands get run, foreign ones get NotRecognized, and it never throws
        //noinspection SuspiciousMethodCalls
        if (!commands.contains(command)) {
            return new CommandOutput(EnumSet.of(CommandErrors.NotRecognized));
        }
        var basicCommand = (BasicCommand)command;
        return basicCommand.execute();
    }

    protected CommandOutput GetReadyState(){
        return MachineHelpers.commandOutputOf(getReadyState());
    }

    private float getReadyState() {
        return readyState ? 1 : 0;
    }
}
