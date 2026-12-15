package Machines.Content.Plow;

import Machines.Basic.BasicMachine;
import Machines.Basic.Components.FuelComponent;

public class Plow extends BasicMachine {
    private final FuelComponent fuel;

    public Plow(String name, float fuelLevel) {
        super(name);
        fuel = new FuelComponent(fuelLevel);
    }

    @Override
    public void init() {
        super.init();
        initComponent(fuel);
    }
}
