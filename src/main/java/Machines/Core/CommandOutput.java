package Machines.Core;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Optional;
import java.util.Set;

public class CommandOutput {
    private final EnumSet<CommandErrors> errors;

    private Float value;

    public void setValue(float value) {
        this.value = value;
    }

    public Optional<Float> tryGetValue() {
        return Optional.ofNullable(value);
    }
    public CommandOutput (){
        this(EnumSet.noneOf(CommandErrors.class));
    }
    public CommandOutput (EnumSet<CommandErrors> errors) {
        this.errors = errors;
    }

    public Set<CommandErrors> getErrors() {
        return  Collections.unmodifiableSet(errors);
    }
}
