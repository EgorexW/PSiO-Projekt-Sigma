package Machines.Helpers;

import Machines.Core.Machine;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class MachineSorters {
    public static <T extends Comparable<T>> List<Machine> SortBy(List<Machine> machines, Function<Machine, T> key) {
        return machines.stream()
                .sorted(Comparator.comparing(key).reversed())
                .toList();
    }

    public static List<Machine> SortByFuel(List<Machine> machines) {
        return SortBy(machines,  m -> CommonTraits.GetFuelLevel(m).orElse(0f));
    }

    public static List<Machine> SortByReadyState(List<Machine> machines){
        return SortBy(machines,  m -> CommonTraits.GetReadyState(m).orElse(false));
    }
}
