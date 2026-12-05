package Machines.Content.WeatherStation;

import Machines.Content.Basic.BasicMachine;
import Machines.Core.CommandOutput;
import Machines.Core.MachineCommand;

import java.util.ArrayList;

public class WeatherStation extends BasicMachine {
    WeatherStation(String name) {
        super(name);
        commands.add(new ReadTemperature(this));
    }

    public float getTemperature() {
        return 36.6f;
    }
}
