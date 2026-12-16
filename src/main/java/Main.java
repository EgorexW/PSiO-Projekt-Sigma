import Simulation.GUIThread;
import Simulation.SimulationThread;

public class Main {
    public static void log(String message) {
        System.out.println(message);
    }

    public static void main(String[] args) {
        log("Ładowanie symulatora w toku...");
        SimulationThread simulationThread = SimulationThread.getInstance();
        GUIThread guiThread = GUIThread.getInstance();
        simulationThread.start();
        guiThread.start();
    }
}
