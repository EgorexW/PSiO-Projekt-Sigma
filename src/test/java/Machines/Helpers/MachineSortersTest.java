package Machines.Helpers;

import Machines.Core.CommandFlags;
import Machines.Core.Machine;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MachineSortersTest {
    @Test
    void sortByPutsHighestKeyFirst() {
        Machine a = new StubMachine("A");
        Machine b = new StubMachine("B");
        Machine c = new StubMachine("C");

        var sorted = MachineSorters.SortBy(List.of(b, a, c), Machine::getName);

        assertEquals(List.of(c, b, a), sorted);
    }

    @Test
    void sortByKeepsOriginalOrderForEqualKeys() {
        Machine first = new StubMachine("Same");
        Machine second = new StubMachine("Same");

        var sorted = MachineSorters.SortBy(List.of(first, second), Machine::getName);

        assertSame(first, sorted.get(0));
        assertSame(second, sorted.get(1));
    }

    @Test
    void sortByDoesNotChangeInputList() {
        Machine a = new StubMachine("A");
        Machine b = new StubMachine("B");
        var input = new ArrayList<>(List.of(a, b));

        MachineSorters.SortBy(input, Machine::getName);

        assertEquals(List.of(a, b), input);
    }

    @Test
    void sortByFuelPutsFullestFirst() {
        Machine low = new StubMachine("Low").with(CommandFlags.FuelLevel, 0.2f);
        Machine high = new StubMachine("High").with(CommandFlags.FuelLevel, 0.9f);
        Machine mid = new StubMachine("Mid").with(CommandFlags.FuelLevel, 0.5f);

        var sorted = MachineSorters.SortByFuel(List.of(low, high, mid));

        assertEquals(List.of(high, mid, low), sorted);
    }

    @Test
    void sortByFuelPutsMachinesWithoutFuelAfterFueledOnes() {
        Machine noFuel = new StubMachine("NoFuel");
        Machine fueled = new StubMachine("Fueled").with(CommandFlags.FuelLevel, 0.1f);

        var sorted = MachineSorters.SortByFuel(List.of(noFuel, fueled));

        assertEquals(List.of(fueled, noFuel), sorted);
    }

    @Test
    void sortByReadyStatePutsReadyFirst() {
        Machine broken = new StubMachine("Broken").with(CommandFlags.ReadyState, 0);
        Machine ready = new StubMachine("Ready").with(CommandFlags.ReadyState, 1);

        var sorted = MachineSorters.SortByReadyState(List.of(broken, ready));

        assertEquals(List.of(ready, broken), sorted);
    }

    @Test
    void sortByReadyStatePutsMachinesWithoutReadyStateAfterReadyOnes() {
        Machine unknown = new StubMachine("Unknown");
        Machine ready = new StubMachine("Ready").with(CommandFlags.ReadyState, 1);

        var sorted = MachineSorters.SortByReadyState(List.of(unknown, ready));

        assertEquals(List.of(ready, unknown), sorted);
    }
}
