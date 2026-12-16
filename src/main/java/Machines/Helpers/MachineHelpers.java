package Machines.Helpers;

import Machines.Core.CommandFlags;
import Machines.Core.CommandOutput;
import Machines.Core.Machine;
import Machines.Core.MachineCommand;

import java.util.ArrayList;
import java.util.List;

public class MachineHelpers {
    public static CommandOutput commandOutputOf(float value) {
        var commandOutput = new CommandOutput();
        commandOutput.setValue(value);
        return commandOutput;
    }
    public static MachineCommand findCommandOfFlag(Machine machine, CommandFlags flag) {
        var commands = machine.getCommands();
        MachineCommand foundCommand = null;
        for(var command : commands){
            if (!command.getFlags().contains(flag)) {
                continue;
            }
            foundCommand = command;
            break;
        }
        return foundCommand;
    }
    public static List<String> listMachinesToString(List<Machine> listMachines) {
        List<String> listStrings = new ArrayList<>();
        for (Machine m : listMachines) {
            listStrings.add(m.getName());
        }
        return listStrings;
    }
}
