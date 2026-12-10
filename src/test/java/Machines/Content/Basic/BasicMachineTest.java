package Machines.Content.Basic;

import Machines.Basic.BasicMachine;
import Machines.Core.CommandErrors;
import Machines.Core.CommandOutput;
import Machines.Core.MachineHelpers;
import Machines.Core.MachineCommand;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class BasicMachineTest {
    static class TestMachine extends BasicMachine {
        int calls = 0;

        TestMachine(String name) {
            super(name);
            addCommand("Count", this::count);
        }

        private CommandOutput count() {
            calls++;
            return MachineHelpers.commandOutputOf(calls);
        }
    }

    @Test
    void runsOwnCommand() {
        var machine = new TestMachine("A");

        var output = machine.executeCommand(machine.getCommands().getFirst());

        assertTrue(output.errors.isEmpty());
        assertEquals(Optional.of(1f), output.tryGetValue());
        assertEquals(1, machine.calls);
    }

    @Test
    void rejectsForeignCommand() {
        var machine = new TestMachine("A");
        MachineCommand foreign = () -> "Count";

        var output = machine.executeCommand(foreign);

        assertEquals(EnumSet.of(CommandErrors.NotRecognized), output.errors);
        assertTrue(output.tryGetValue().isEmpty());
        assertEquals(0, machine.calls);
    }

    @Test
    void rejectsCommandOfAnotherMachineOfTheSameType() {
        var first = new TestMachine("A");
        var second = new TestMachine("B");

        var output = first.executeCommand(second.getCommands().getFirst());

        assertEquals(EnumSet.of(CommandErrors.NotRecognized), output.errors);
        assertEquals(0, first.calls);
        assertEquals(0, second.calls);
    }

    @Test
    void commandListCannotBeModifiedFromOutside() {
        var machine = new TestMachine("A");

        assertThrows(UnsupportedOperationException.class, () -> machine.getCommands().clear());
    }
}
