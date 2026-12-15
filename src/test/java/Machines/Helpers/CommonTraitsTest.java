package Machines.Helpers;

import Machines.Core.CommandFlags;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class CommonTraitsTest {
    @Test
    void machineWithoutReadyStateCommandHasNoReadyState() {
        var machine = new StubMachine("A").with(CommandFlags.FuelLevel, 1);

        assertEquals(Optional.empty(), CommonTraits.GetReadyState(machine));
    }

    @Test
    void positiveValueMeansReady() {
        var machine = new StubMachine("A").with(CommandFlags.ReadyState, 1);

        assertEquals(Optional.of(true), CommonTraits.GetReadyState(machine));
    }

    @Test
    void zeroMeansNotReady() {
        var machine = new StubMachine("A").with(CommandFlags.ReadyState, 0);

        assertEquals(Optional.of(false), CommonTraits.GetReadyState(machine));
    }

    @Test
    void readyStateCommandWithoutValueGivesNoReadyState() {
        var machine = new StubMachine("A").withoutValue(CommandFlags.ReadyState);

        assertEquals(Optional.empty(), CommonTraits.GetReadyState(machine));
    }
}
