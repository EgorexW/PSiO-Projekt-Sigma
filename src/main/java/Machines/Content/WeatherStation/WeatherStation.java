package Machines.Content.WeatherStation;

import Machines.Basic.BasicCommand;
import Machines.Basic.BasicMachine;
import Machines.Core.CommandOutput;
import Machines.Helpers.MachineHelpers;

import WeatherSystem.Weather;
import WeatherSystem.Observer;

public class WeatherStation extends BasicMachine implements Observer {
    Weather weatherData;
    public WeatherStation(String name) {
        super(name);
    }

    private CommandOutput ReadTemperature() {
        return MachineHelpers.commandOutputOf(getTemperature());
    }

    public float getTemperature() {
        return (float) weatherData.getTemperature();
    }

    @Override
    public void update(Weather w)
    {
        weatherData = w;
    }

    @Override
    public void init() {
        super.init();
        addCommand(new BasicCommand("Read Temperature", this::ReadTemperature));
    }
}
