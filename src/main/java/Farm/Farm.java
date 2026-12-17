package Farm;

import Machines.Core.MachinesManager;

public class Farm {
    private final Owner owner;

    private final String name;
    private final int size_x;
    private final int size_y;

    private MachinesManager machinesManager;

    private static volatile Farm instance;

    public Farm(Owner owner, String name, int size_x,  int size_y) {
        this.owner = owner;
        this.name = name;
        this.size_x = size_x;
        this.size_y = size_y;

        this.machinesManager = new MachinesManager();
    }

    public static Farm getInstance(Owner owner, String name, int size_x,  int size_y) {
        Farm result = instance;
        if (result == null) {
            synchronized (Farm.class) {
                if (instance == null) {
                    instance = new Farm(owner, name, size_x, size_y);
                }
                return instance;
            }
        }
        return result;
    }

    public MachinesManager getMachinesManager() {
        return machinesManager;
    }

    public String getName() {
        return name;
    }
    public int getSize_x() {
        return size_x;
    }
    public int getSize_y() {
        return size_y;
    }
}
