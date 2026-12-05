package Machines.Content.WeatherStation;

import Machines.Content.Basic.BasicCommand;
import Machines.Content.Basic.BasicMachine;
import Machines.Core.CommandOutput;
import Machines.Core.MachineCommand;

import java.util.ArrayList;

public class WeatherStation extends BasicMachine {
    WeatherStation(String name) {
        super(name);
        commands.add(new BasicCommand("Read Temperature", this::ReadTemperature));
    }

    private CommandOutput ReadTemperature() {
        return CommandOutput.of(getTemperature());
    }

    public float getTemperature() {
        return 36.6f;
    }
}
