package Machines.Content.WeatherStation;

import Machines.Core.MachineCommand;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class WeatherStationTest {
    @Test
    void exposesReadTemperatureCommand() {
        var station = new WeatherStation("Roof");
        station.init();

        var names = station.getCommands().stream().map(MachineCommand::getName).toList();

        assertTrue(names.contains("Read Temperature"));
    }

    @Test
    void readTemperatureReturnsStationTemperature() {
        var station = new WeatherStation("Roof");
        station.init();
        var command = station.getCommands().stream().filter(c -> c.getName().equals("Read Temperature")).findFirst().orElseThrow();

        var output = station.executeCommand(command);

        assertTrue(output.getErrors().isEmpty());
        assertEquals(Optional.of(station.getTemperature()), output.tryGetValue());
    }

    @Test
    void nameContainsTypeAndGivenName() {
        var station = new WeatherStation("Roof");
        station.init();

        assertEquals("WeatherStation: Roof", station.getName());
    }
}
