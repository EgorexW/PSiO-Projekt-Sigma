package Machines.Systems;

import Machines.Core.CommandFlags;
import Machines.Core.Machine;

import java.util.Optional;

public class FuelSystem {
    public static Optional<Float> GetFuelLevel(Machine machine){
        var commands = machine.getCommands();
        Optional<Float> fuelLevel = Optional.empty();
        for(var command : commands){
            if (!command.getFlags().contains(CommandFlags.FuelLevel)) {
                continue;
            }
            if (fuelLevel.isPresent()){
                IO.println("Warning: More than one FuelLevel command for " + machine.getName());
                break;
            }
            fuelLevel = machine.executeCommand(command).tryGetValue();
        }
        return fuelLevel;
    }
}
