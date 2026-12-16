package Machines.Helpers;

import Machines.Core.*;

import java.lang.classfile.instruction.DiscontinuedInstruction;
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
        for (var command : commands) {
            if (!command.getFlags().contains(flag)) {
                continue;
            }
            foundCommand = command;
            break;
        }
        return foundCommand;
    }
    public static <T> List<String> listToString(List<T> items) {
        List<String> listStrings = new ArrayList<>();
        if (items == null) {
            return listStrings;
        }
        for (T item : items) {
            if (item instanceof Nameable named) {
                listStrings.add(named.getName());
            }
        }
        return listStrings;
    }

}
