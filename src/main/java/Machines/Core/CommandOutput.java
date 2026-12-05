package Machines.Core;

import java.util.EnumSet;
import java.util.Optional;

public class CommandOutput {
    public EnumSet<CommandErrors> errors = EnumSet.noneOf(CommandErrors.class);

    private Float value;

    public void setValue(float value) {
        this.value = value;
    }

    public Optional<Float> tryGetValue() {
        return Optional.ofNullable(value);
    }
}
