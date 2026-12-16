package Simulation;

import Farm.Farm;
import Farm.Owner;
import Machines.Content.WeatherStation.WeatherStation;
import Machines.Core.Machine;
import Machines.Core.MachineCommand;
import Machines.Helpers.MachineHelpers;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public class SimulationThread extends SimThread {
    private static volatile SimulationThread instance;
    private volatile boolean running = true;

    private static final long TARGET_TPS = 20;
    private static final long STEP_NANOS = TimeUnit.SECONDS.toNanos(1) / TARGET_TPS;

    private static final long CHANGE_INTERVAL_NANOS = TimeUnit.SECONDS.toNanos(10);

    private long changeCount = 0;

    public static volatile Farm farm;

    private volatile Machine chosenMachine;

    private volatile Consumer<List<Machine>> machinesConsumer = s -> {};
    private volatile Consumer<List<MachineCommand>> commandsConsumer = s -> {};

    private SimulationThread() {
        log("Tworzę główny wątek symulatora...");

        Owner owner = new Owner("OwnerTester");
        SimulationThread.farm = Farm.getInstance(owner, "TestFarm", 10, 10);

        farm.getMachinesManager().addMachine(new WeatherStation("TestStacjaPogodowa"));
    }

    public static SimulationThread getInstance() {
        SimulationThread result = instance;
        if (result == null) {
            synchronized (SimulationThread.class) {
                result = instance;
                if (result == null) {
                    instance = result = new SimulationThread();
                }
            }
        }
        return result;
    }

    public void requestStop() {
        running = false;
        interrupt();
    }

    @Override
    public void run() {
        try {
            super.run();

            long nextChangeAt = System.nanoTime() + CHANGE_INTERVAL_NANOS;

            while (running && !Thread.currentThread().isInterrupted()) {
                long start = System.nanoTime();

                machinesConsumer.accept(SimulationThread.farm.getMachinesManager().getMachines());


                if (this.chosenMachine != null)
                    commandsConsumer.accept(this.chosenMachine.getCommands());

                try {
                    if (start - nextChangeAt >= 0) {
                        stepSimulation(CHANGE_INTERVAL_NANOS);
                        nextChangeAt += CHANGE_INTERVAL_NANOS;
                    }

                    publishStateSnapshot();
                } catch (Exception tickError) {
                    tickError.printStackTrace();
                }

                long elapsed = System.nanoTime() - start;
                long sleepNanos = STEP_NANOS - elapsed;
                if (sleepNanos > 0) {
                    Thread.sleep(sleepNanos / 1_000_000L, (int) (sleepNanos % 1_000_000L));
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            cleanup();
            onThreadExit();
        }
    }

    private void stepSimulation(long deltaNanos) {
        changeCount++;
        log("Iteracja symulacji #" + changeCount + " (co " + TimeUnit.NANOSECONDS.toSeconds(deltaNanos) + " s)");
        // TODO: logika zmian w farmie
    }

    public void setMachinesConsumer(Consumer<List<Machine>> listener) {
        machinesConsumer = listener;
    }

    public Machine getChosenMachine() {
        return chosenMachine;
    }

    public void setChosenMachine(Machine chosenMachine) {
        this.chosenMachine = chosenMachine;
        publishStateSnapshot();
    }

    public void setCommandsConsumer(Consumer<List<MachineCommand>> listener) {
        commandsConsumer = listener;
    }

    private void publishStateSnapshot() {
        machinesConsumer.accept(SimulationThread.farm.getMachinesManager().getMachines());
        if (this.chosenMachine != null)
            commandsConsumer.accept(this.chosenMachine.getCommands());
    }

    private void cleanup() {
        // TODO: serializacja tu bedzie do plikow i wylaczanie wątku potem
    }
}