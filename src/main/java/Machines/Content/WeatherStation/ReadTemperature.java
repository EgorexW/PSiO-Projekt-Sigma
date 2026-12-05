package Machines.Content.WeatherStation;

import Machines.Content.Basic.GetCommand;
import Machines.Core.CommandOutput;
import Machines.Core.CommandType;
import Machines.Core.Machine;
import Machines.Core.MachineCommand;

public class ReadTemperature extends GetCommand {
    WeatherStation weatherStation;

    public ReadTemperature(WeatherStation weatherStation) {
        this.weatherStation = weatherStation;
    }

    @Override
    public CommandOutput execute() {
        var commandOutput = new CommandOutput();
        commandOutput.setValue(weatherStation.getTemperature());
        return commandOutput;
    }
}
