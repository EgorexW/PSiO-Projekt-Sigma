package Machines.Content.WeatherStation;

import Machines.Content.Basic.BasicMachine;
import Machines.Core.CommandOutput;
import Machines.Core.MachineHelpers;

public class WeatherStation extends BasicMachine {
    public WeatherStation(String name) {
        super(name);
        addCommand("Read Temperature", this::ReadTemperature);
    }

    private CommandOutput ReadTemperature() {
        return MachineHelpers.commandOutputOf(getTemperature());
    }

    public float getTemperature() {
        return 36.6f;
    }
}
