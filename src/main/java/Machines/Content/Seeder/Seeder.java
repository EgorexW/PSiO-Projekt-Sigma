package Machines.Content.Seeder;

import Machines.Basic.BasicMachine;
import Machines.Basic.Components.FuelComponent;

public class Seeder extends BasicMachine {
    private final FuelComponent fuel;

    public Seeder(String name, float fuelLevel) {
        super(name);
        fuel = new FuelComponent(fuelLevel);
    }

    @Override
    public void init() {
        super.init();
        initComponent(fuel);
    }
}
