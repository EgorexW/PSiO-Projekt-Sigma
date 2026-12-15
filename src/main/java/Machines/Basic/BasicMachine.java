package Machines.Basic;

import Machines.Basic.Components.ReadyStateComponent;
import Machines.Core.CommandErrors;
import Machines.Core.CommandOutput;
import Machines.Core.Machine;
import Machines.Core.MachineCommand;

import java.io.Serial;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;

public abstract class BasicMachine implements Machine {
    private final String name;
    protected transient List<BasicCommand> commands;
    protected ReadyStateComponent readyStateComponent = new ReadyStateComponent();

    protected BasicMachine(String name) {
        this.name = name;
    }

    public void init() {
        commands = new ArrayList<>();
        initComponent(readyStateComponent);
    }

    protected void initComponent(MachineComponent component) {
        addCommands(component.getCommands());
    }

    private void addCommands(List<BasicCommand> commands) {
        for (BasicCommand command : commands) {
            addCommand(command);
        }
    }

    protected void addCommand(BasicCommand command) {
        commands.add(command);
    }

    @Override
    public List<MachineCommand> getCommands() {
        return Collections.unmodifiableList(commands);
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
        var basicCommand = (BasicCommand) command;
        return basicCommand.execute();
    }

    @Serial
    protected Object readResolve() {
        init();
        return this;
    }
}
