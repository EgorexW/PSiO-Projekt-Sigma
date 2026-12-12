package Machines.Core;

import Machines.Helpers.MachineHelpers;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class CommandOutputTest {
    @Test
    void ofCarriesValueAndNoErrors() {
        var output = MachineHelpers.commandOutputOf(2.5f);

        assertEquals(Optional.of(2.5f), output.tryGetValue());
        assertTrue(output.getErrors().isEmpty());
    }

    @Test
    void newOutputHasNoValueAndNoErrors() {
        var output = new CommandOutput();

        assertTrue(output.tryGetValue().isEmpty());
        assertTrue(output.getErrors().isEmpty());
    }

    @Test
    void errorsCannotBeModifiedFromOutside() {
        var output = new CommandOutput();

        assertThrows(UnsupportedOperationException.class, () -> output.getErrors().add(CommandErrors.NotRecognized));
    }
}
