package Machines.Content.Tractor;

import Machines.Basic.BasicMachine;
import Machines.Core.CommandFlags;
import Machines.Core.CommandOutput;
import Machines.Core.MachineHelpers;

import java.util.EnumSet;

public class Tractor extends BasicMachine {
    private float fuelLevel;
    private float fuelTankCapacity;

    public Tractor(String name, float fuelLevel) {
        super(name);
        this.fuelLevel = Math.max(0.0f, fuelLevel);
        this.fuelTankCapacity = Math.max(0.0f, this.fuelLevel);

        addCommand(
                "Get fuel level",
                EnumSet.of(CommandFlags.FuelLevel),
                this::getFuelLevelCommand
        );
    }

    private CommandOutput getFuelLevelCommand() {
        return MachineHelpers.commandOutputOf(fuelLevel);
    }
}

