package Machines.Helpers;

import Machines.Core.CommandFlags;
import Machines.Core.CommandOutput;
import Machines.Core.Machine;
import Machines.Core.MachineCommand;

public class MachineHelpers {
    public static CommandOutput commandOutputOf(float value) {
        var commandOutput = new CommandOutput();
        commandOutput.setValue(value);
        return commandOutput;
    }

    public static MachineCommand findCommandOfFlag(Machine machine, CommandFlags flag) {
        var commands = machine.getCommands();
        MachineCommand foundCommand = null;
        for (var command : commands) {
            if (!command.getFlags().contains(flag)) {
                continue;
            }
            foundCommand = command;
            break;
        }
        return foundCommand;
    }
}
