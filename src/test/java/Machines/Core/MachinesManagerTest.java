package Machines.Core;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MachinesManagerTest {
    static class StubMachine implements Machine {
        @Override
        public String getName() {
            return "Stub";
        }

        @Override
        public List<MachineCommand> getCommands() {
            return List.of();
        }

        @Override
        public void init() {
        }

        @Override
        public CommandOutput executeCommand(MachineCommand command) {
            return new CommandOutput();
        }
    }

    @Test
    void startsEmpty() {
        var manager = new MachinesManager();

        assertTrue(manager.getMachines().isEmpty());
    }

    @Test
    void returnsAddedMachinesInOrder() {
        var manager = new MachinesManager();
        var first = new StubMachine();
        var second = new StubMachine();

        manager.addMachine(first);
        manager.addMachine(second);

        assertEquals(List.of(first, second), manager.getMachines());
    }

    @Test
    void machineListCannotBeModifiedFromOutside() {
        var manager = new MachinesManager();

        assertThrows(UnsupportedOperationException.class, () -> manager.getMachines().add(new StubMachine()));
    }
}
