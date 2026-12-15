package Machines.Helpers;

import Machines.Basic.BasicCommand;
import Machines.Basic.BasicMachine;
import Machines.Core.CommandFlags;
import Machines.Core.CommandOutput;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.Optional;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.*;

public class FuelSystemTest {
    static class TestMachine extends BasicMachine {
        int calls = 0;

        TestMachine() {
            super("Test");
            init();
        }

        TestMachine withCommand(String name, Supplier<CommandOutput> command) {
            addCommand(new BasicCommand(name, () -> {
                calls++;
                return command.get();
            }));
            return this;
        }

        TestMachine withFuelCommand(Supplier<CommandOutput> command) {
            addCommand(new BasicCommand("Fuel", EnumSet.of(CommandFlags.FuelLevel), () -> {
                calls++;
                return command.get();
            }));
            return this;
        }
    }

    @Test
    void machineWithoutFuelCommandHasNoFuelLevel() {
        var machine = new TestMachine().withCommand("Other", () -> MachineHelpers.commandOutputOf(5));

        assertEquals(Optional.empty(), CommonTraits.GetFuelLevel(machine));
    }

    @Test
    void commandsWithoutFuelFlagAreNotExecuted() {
        var machine = new TestMachine().withCommand("Other", () -> MachineHelpers.commandOutputOf(5));

        CommonTraits.GetFuelLevel(machine);

        assertEquals(0, machine.calls);
    }

    @Test
    void returnsValueOfFuelCommand() {
        var machine = new TestMachine()
                .withCommand("Other", () -> MachineHelpers.commandOutputOf(5))
                .withFuelCommand(() -> MachineHelpers.commandOutputOf(0.75f));

        assertEquals(Optional.of(0.75f), CommonTraits.GetFuelLevel(machine));
        assertEquals(1, machine.calls);
    }

    @Test
    void fuelCommandWithoutValueGivesNoFuelLevel() {
        var machine = new TestMachine().withFuelCommand(CommandOutput::new);

        assertEquals(Optional.empty(), CommonTraits.GetFuelLevel(machine));
    }

    @Test
    void withTwoFuelCommandsFirstWins() {
        var machine = new TestMachine()
                .withFuelCommand(() -> MachineHelpers.commandOutputOf(1))
                .withFuelCommand(() -> MachineHelpers.commandOutputOf(2));

        assertEquals(Optional.of(1f), CommonTraits.GetFuelLevel(machine));
        assertEquals(1, machine.calls);
    }
}
