package Machines.Content.Tractor;

import Machines.Basic.BasicMachine;
import Machines.Basic.Components.FuelComponent;

public class Tractor extends BasicMachine {
    private final FuelComponent fuel;

    public Tractor(String name, float fuelLevel) {
        super(name);
        fuel = new FuelComponent(fuelLevel);
    }

    @Override
    public void init() {
        super.init();
        initComponent(fuel);
    }
}
