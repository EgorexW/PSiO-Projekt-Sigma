package Simulation;

import Farm.Farm;
import Farm.Owner;
import Machines.Content.WeatherStation.WeatherStation;
import Machines.Core.Machine;
import Machines.Core.MachineCommand;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public class SimulationThread extends SimThread {
    private volatile boolean running = true;

    private static volatile Farm farm;
    private static volatile SimulationThread instance;

    private static final long TARGET_TPS = 20;
    private static final long STEP_NANOS = TimeUnit.SECONDS.toNanos(1) / TARGET_TPS;
    private static final long CHANGE_INTERVAL_NANOS = TimeUnit.SECONDS.toNanos(10);

    private long changeCount = 0;

    private volatile Machine chosenMachine;
    private volatile MachineCommand chosenCommand;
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

            // Pierwsza aktualizacja
            publishStateSnapshot();

            while (running && !Thread.currentThread().isInterrupted()) {
                long start = System.nanoTime();

                try {
                    // Jeśli minęła chwila od startu, wywołujemy stepSimulation()
                    if (start - nextChangeAt >= 0) {
                        stepSimulation(CHANGE_INTERVAL_NANOS);
                        nextChangeAt += CHANGE_INTERVAL_NANOS;
                        // ... i publikujemy snapshot
                        publishStateSnapshot();
                    }
                } catch (Exception tickError) {
                    tickError.printStackTrace();
                }

                long elapsed = System.nanoTime() - start;
                long sleepNanos = STEP_NANOS - elapsed;
                if (sleepNanos > 0) {
                    // Tego trochę nie rozumiem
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

    public static Farm getFarm() {
        return farm;
    }

    private void stepSimulation(long deltaNanos) {
        changeCount++;
        log("Iteracja symulacji #" + changeCount + " (co " + TimeUnit.NANOSECONDS.toSeconds(deltaNanos) + " s)");
        // TODO: Logika zmian na farmie
    }

    public void setMachinesConsumer(Consumer<List<Machine>> listener) {
        /**
         *  Ustawiamy zachowanie machinesConsumer na umawianą już aktualizację ListView
         * */
        List<Machine> snapshot;
        synchronized (this) {   // Tylko jeden wątek na raz może wykonać ten kod
            machinesConsumer = listener != null ? listener : s -> {};
            snapshot = getMachinesSnapshot();
        }
        machinesConsumer.accept(snapshot);
    }

    public Machine getChosenMachine() {
        return chosenMachine;
    }

    public MachineCommand getChosenCommand() {
        return chosenCommand;
    }

    public void setChosenMachine(Machine chosenMachine) {
        synchronized (this) {
            this.chosenMachine = chosenMachine;
        }
        //  PublishStateSnapshot w celu aktualizacji GUI
        publishStateSnapshot();
    }

    public void setChosenCommand(MachineCommand chosenCommand) {
        synchronized (this) {
            this.chosenCommand = chosenCommand;
        }
        publishStateSnapshot();
    }

    public void setCommandsConsumer(Consumer<List<MachineCommand>> listener) {
        List<MachineCommand> snapshot = null;
        synchronized (this) {
            commandsConsumer = listener != null ? listener : s -> {};
            if (chosenMachine != null) {
                snapshot = List.copyOf(chosenMachine.getCommands());
            }
        }
        if (snapshot != null) {
            commandsConsumer.accept(snapshot);
        }
    }


    private List<Machine> getMachinesSnapshot() {
        // Jeśli farma nie istnieje, to zwracamy pustą listę
        Farm currentFarm = SimulationThread.farm;
        if (currentFarm == null) {
            return List.of();
        }
        return List.copyOf(currentFarm.getMachinesManager().getMachines());
    }

    private void cleanup() {
        // TODO: Zapis danych do plików
    }

    public void publishStateSnapshot() {
        machinesConsumer.accept(getMachinesSnapshot());

        Machine currentMachine = this.chosenMachine;
        if (currentMachine != null) {
            commandsConsumer.accept(currentMachine.getCommands());
        }
    }
}