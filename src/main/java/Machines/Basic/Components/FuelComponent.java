package Machines.Basic.Components;

import Machines.Basic.BasicCommand;
import Machines.Basic.MachineComponent;
import Machines.Core.CommandFlags;
import Machines.Core.CommandOutput;
import Machines.Helpers.MachineHelpers;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public class FuelComponent implements MachineComponent {
    private float fuelLevel; // We assume fuel level from 0 to 1

    public FuelComponent(float fuelLevel) {
        this.fuelLevel = Math.clamp(fuelLevel, 0, 1);
    }

    public float getFuelLevel() {
        return fuelLevel;
    }
    public void changeFuelLevel(float change) {
        fuelLevel = Math.clamp(fuelLevel + change, 0, 1);
    }

    private CommandOutput getFuelLevelCommand() {
        return MachineHelpers.commandOutputOf(getFuelLevel());
    }

    @Override
    public List<BasicCommand> getCommands() {
        var list = new ArrayList<BasicCommand>();
        list.add(        new BasicCommand("Get fuel level",
                EnumSet.of(CommandFlags.FuelLevel),
                this::getFuelLevelCommand));
        return list;
    }
}
