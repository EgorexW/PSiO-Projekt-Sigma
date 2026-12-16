package Machines.Core;

import Machines.Basic.BasicMachine;
import Machines.Basic.Components.FuelComponent;
import Machines.Content.WeatherStation.WeatherStation;
import Machines.Helpers.CommonTraits;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class MachineSerializationTest {
    // Static on purpose: a non-static inner or anonymous class captures the test instance, which is not serializable.
    static class ReadyStateMachine extends BasicMachine {
        ReadyStateMachine() {
            super("Ready");
        }

        void breakDown() {
            readyStateComponent.setReadyState(false);
        }
    }

    static class FuelMachine extends BasicMachine {
        private final FuelComponent fuel = new FuelComponent(0.3f);

        FuelMachine() {
            super("Fuel");
        }

        @Override
        public void init() {
            super.init();
            initComponent(fuel);
        }

        void burn(float amount) {
            fuel.changeFuelLevel(-amount);
        }
    }

    private static MachinesManager roundTrip(MachinesManager manager) throws IOException, ClassNotFoundException {
        var bytes = new ByteArrayOutputStream();
        try (var out = new ObjectOutputStream(bytes)) {
            out.writeObject(manager);
        }
        try (var in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            return (MachinesManager) in.readObject();
        }
    }

    private static MachineCommand commandNamed(Machine machine, String name) {
        return machine.getCommands().stream().filter(c -> c.getName().equals(name)).findFirst().orElseThrow();
    }

    @Test
    void weatherStationSurvivesManagerRoundTrip() throws Exception {
        var manager = new MachinesManager();
        var station = new WeatherStation("Roof");
        manager.addMachine(station);

        var loaded = roundTrip(manager);

        assertEquals(1, loaded.getMachines().size());
        var loadedStation = loaded.getMachines().getFirst();
        assertEquals(station.getName(), loadedStation.getName());
        assertEquals(Optional.of(true), CommonTraits.GetReadyState(loadedStation));
        var temperature = loadedStation.executeCommand(commandNamed(loadedStation, "Read Temperature"));
        assertTrue(temperature.getErrors().isEmpty());
        assertEquals(Optional.of(station.getTemperature()), temperature.tryGetValue());
    }

    @Test
    void readyStateSurvivesRoundTrip() throws Exception {
        var manager = new MachinesManager();
        var machine = new ReadyStateMachine();
        manager.addMachine(machine);
        machine.breakDown();

        var loaded = roundTrip(manager);

        assertEquals(Optional.of(false), CommonTraits.GetReadyState(loaded.getMachines().getFirst()));
    }

    @Test
    void componentStateSurvivesRoundTrip() throws Exception {
        var manager = new MachinesManager();
        var machine = new FuelMachine();
        manager.addMachine(machine);
        assertEquals(Optional.of(0.3f), CommonTraits.GetFuelLevel(machine));
        machine.burn(0.25f);

        var loaded = roundTrip(manager);

        var loadedMachine = loaded.getMachines().getFirst();
        assertEquals(Optional.of(0.3f - 0.25f), CommonTraits.GetFuelLevel(loadedMachine));
        assertEquals("Get fuel level", commandNamed(loadedMachine, "Get fuel level").getName());
    }

    @Test
    void commandsOfLoadedMachinesAreRecognized() throws Exception {
        var manager = new MachinesManager();
        manager.addMachine(new WeatherStation("Roof"));
        manager.addMachine(new FuelMachine());
        manager.addMachine(new ReadyStateMachine());

        var loaded = roundTrip(manager);

        for (Machine machine : loaded.getMachines()) {
            assertFalse(machine.getCommands().isEmpty());
            for (MachineCommand command : List.copyOf(machine.getCommands())) {
                var output = machine.executeCommand(command);
                assertFalse(output.getErrors().contains(CommandErrors.NotRecognized), machine.getName() + ": " + command.getName());
            }
        }
    }
}
