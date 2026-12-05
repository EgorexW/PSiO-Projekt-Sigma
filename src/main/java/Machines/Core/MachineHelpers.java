package Machines.Core;

public class MachineHelpers {
    public static CommandOutput commandOutputOf(float value) {
        var commandOutput = new CommandOutput();
        commandOutput.setValue(value);
        return commandOutput;
    }
}
