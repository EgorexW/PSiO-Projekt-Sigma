package Machines.Content.Basic;

import Machines.Basic.BasicCommand;
import Machines.Basic.BasicMachine;
import Machines.Core.CommandErrors;
import Machines.Core.CommandFlags;
import Machines.Core.CommandOutput;
import Machines.Helpers.CommonTraits;
import Machines.Helpers.MachineHelpers;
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
            init();
        }

        @Override
        public void init() {
            super.init();
            addCommand(new BasicCommand("Count", this::count));
        }

        void breakDown() {
            readyStateComponent.setReadyState(false);
        }

        private CommandOutput count() {
            calls++;
            return MachineHelpers.commandOutputOf(calls);
        }
    }

    @Test
    void runsOwnCommand() {
        var machine = new TestMachine("A");

        var output = machine.executeCommand(machine.getCommands().getLast());

        assertTrue(output.getErrors().isEmpty());
        assertEquals(Optional.of(1f), output.tryGetValue());
        assertEquals(1, machine.calls);
    }

    @Test
    void rejectsForeignCommand() {
        var machine = new TestMachine("A");
        MachineCommand foreign = new BasicCommand("Count", () -> MachineHelpers.commandOutputOf(0));

        var output = machine.executeCommand(foreign);

        assertEquals(EnumSet.of(CommandErrors.NotRecognized), output.getErrors());
        assertTrue(output.tryGetValue().isEmpty());
        assertEquals(0, machine.calls);
    }

    @Test
    void rejectsCommandOfAnotherMachineOfTheSameType() {
        var first = new TestMachine("A");
        var second = new TestMachine("B");

        var output = first.executeCommand(second.getCommands().getFirst());

        assertEquals(EnumSet.of(CommandErrors.NotRecognized), output.getErrors());
        assertEquals(0, first.calls);
        assertEquals(0, second.calls);
    }

    @Test
    void commandAddedWithoutFlagsHasNoFlags() {
        var machine = new TestMachine("A");

        assertTrue(machine.getCommands().getLast().getFlags().isEmpty());
    }

    @Test
    void commandAddedWithFlagsExposesThem() {
        var machine = new TestMachine("A") {
            @Override
            public void init() {
                super.init();
                addCommand(new BasicCommand("Fuel", EnumSet.of(CommandFlags.FuelLevel), () -> MachineHelpers.commandOutputOf(1)));
            }
        };

        assertEquals(EnumSet.of(CommandFlags.FuelLevel), machine.getCommands().getLast().getFlags());
    }

    @Test
    void commandFlagsCannotBeModifiedFromOutside() {
        var machine = new TestMachine("A");

        assertThrows(UnsupportedOperationException.class, () -> machine.getCommands().getFirst().getFlags().add(CommandFlags.FuelLevel));
    }

    @Test
    void commandListCannotBeModifiedFromOutside() {
        var machine = new TestMachine("A");

        assertThrows(UnsupportedOperationException.class, () -> machine.getCommands().clear());
    }

    @Test
    void everyMachineHasExactlyOneReadyStateCommand() {
        var machine = new TestMachine("A");

        var readyCommands = machine.getCommands().stream().filter(c -> c.getFlags().contains(CommandFlags.ReadyState)).count();

        assertEquals(1, readyCommands);
    }

    @Test
    void newMachineIsReady() {
        var machine = new TestMachine("A");

        assertEquals(Optional.of(true), CommonTraits.GetReadyState(machine));
    }

    @Test
    void brokenMachineIsNotReady() {
        var machine = new TestMachine("A");

        machine.breakDown();

        assertEquals(Optional.of(false), CommonTraits.GetReadyState(machine));
    }
}
