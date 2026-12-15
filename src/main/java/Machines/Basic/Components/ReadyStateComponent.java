package Machines.Basic.Components;

import Machines.Basic.BasicCommand;
import Machines.Basic.MachineComponent;
import Machines.Core.CommandFlags;
import Machines.Core.CommandOutput;
import Machines.Core.MachineCommand;
import Machines.Helpers.MachineHelpers;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public class ReadyStateComponent implements MachineComponent {
    private boolean readyState = true;

    public CommandOutput GetReadyState(){
        return MachineHelpers.commandOutputOf(getReadyStateFloat());
    }

    public float getReadyStateFloat() {
        return readyState ? 1 : 0;
    }
    public boolean getReadyState() {
        return readyState;
    }

    public void setReadyState(boolean readyState) {
        this.readyState = readyState;
    }

    @Override
    public List<BasicCommand> getCommands() {
        var list = new ArrayList<BasicCommand>();
        list.add(new BasicCommand("Get Ready State", EnumSet.of(CommandFlags.ReadyState), this::GetReadyState));
        return list;
    }
}
