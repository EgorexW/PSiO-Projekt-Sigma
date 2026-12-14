package Simulation;

public abstract class SimThread extends Thread {
    protected void log(String message) {
        System.out.println("[PWr Farm Sim Log]" + message);
    }

    @Override
    public void run() {
        log("Uruchamiam wątek...");
    }

    protected void onThreadExit() {
        log("Kończę pracę wątku...");
    }
}
