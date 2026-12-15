package Machines.Content.WeatherStation;

import Machines.Basic.BasicCommand;
import Machines.Basic.BasicMachine;
import Machines.Core.CommandOutput;
import Machines.Helpers.MachineHelpers;

public class WeatherStation extends BasicMachine {
    public WeatherStation(String name) {
        super(name);
    }

    private CommandOutput ReadTemperature() {
        return MachineHelpers.commandOutputOf(getTemperature());
    }

    public float getTemperature() {
        return 36.6f;
    }

    @Override
    public void init() {
        super.init();
        addCommand(new BasicCommand("Read Temperature", this::ReadTemperature));
    }
}
