package Machines.Core;

import java.util.EnumSet;
import java.util.Optional;

public class CommandOutput {
    public EnumSet<CommandValidation> validation = EnumSet.noneOf(CommandValidation.class);

    Float value;

    public void setValue(float value) {
        this.value = value;
    }

    public Optional<Float> tryGetValue() {
        return Optional.ofNullable(value);
    }

    // Helpers

    public static CommandOutput of(float value) {
        var commandOutput = new CommandOutput();
        commandOutput.value = value;
        return commandOutput;
    }
}
