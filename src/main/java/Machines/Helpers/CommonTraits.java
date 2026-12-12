package Machines.Helpers;

import Machines.Core.CommandFlags;
import Machines.Core.Machine;
import Machines.Core.MachineCommand;

import java.util.Optional;

public class CommonTraits {
    public static Optional<Float> GetFuelLevel(Machine machine){
        MachineCommand foundCommand = MachineHelpers.findCommandOfFlag(machine, CommandFlags.FuelLevel);
        if (foundCommand == null){
            return Optional.empty();
        }
        return machine.executeCommand(foundCommand).tryGetValue();
    }

    public static Optional<Boolean> GetReadyState(Machine machine){
        MachineCommand foundCommand = MachineHelpers.findCommandOfFlag(machine, CommandFlags.ReadyState);
        if (foundCommand == null){
            return Optional.empty();
        }
        var value = machine.executeCommand(foundCommand).tryGetValue();
        if (value.isPresent()){
            return Optional.of(value.get() > 0);
        }
        return Optional.empty();
    }
}
