package Simulation;

import Farm.Farm;

import java.util.concurrent.TimeUnit;

public class SimulationThread extends SimThread {
    private static volatile SimulationThread instance;
    private volatile boolean running = true;

    private static final long TARGET_TPS = 20;
    private static final long STEP_NANOS = TimeUnit.SECONDS.toNanos(1) / TARGET_TPS;

    private SimulationThread() {
        log("Tworzę główny wątek symulatora...");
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

            Owner owner = Owner.getInstance();
            Farm farm = Farm.getInstance()

            while (running && !Thread.currentThread().isInterrupted()) {
                long start = System.nanoTime();

                stepSimulation(STEP_NANOS);
                publishStateSnapshot();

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

    }

    private void publishStateSnapshot() {
        // Opcjonalna publikacja aktualnego stanu dla UI
    }

    private void cleanup() {
        // Sprzątanie zasobów po zatrzymaniu wątku
    }
}