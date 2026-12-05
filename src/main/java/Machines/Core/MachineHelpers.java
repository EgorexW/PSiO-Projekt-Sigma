package Machines.Core;

public class MachineHelpers {
    public static CommandOutput of(float value) {
        var commandOutput = new CommandOutput();
        commandOutput.setValue(value);
        return commandOutput;
    }
}
