package Machines.Content.WeatherStation;

import Machines.Core.MachineCommand;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class WeatherStationTest {
    @Test
    void exposesReadTemperatureCommand() {
        var station = new WeatherStation("Roof");

        var names = station.getCommands().stream().map(MachineCommand::getName).toList();

        assertEquals(List.of("Read Temperature"), names);
    }

    @Test
    void readTemperatureReturnsStationTemperature() {
        var station = new WeatherStation("Roof");
        var command = station.getCommands().getFirst();

        var output = station.executeCommand(command);

        assertTrue(output.getErrors().isEmpty());
        assertEquals(Optional.of(station.getTemperature()), output.tryGetValue());
    }

    @Test
    void nameContainsTypeAndGivenName() {
        var station = new WeatherStation("Roof");

        assertEquals("WeatherStation: Roof", station.getName());
    }
}
