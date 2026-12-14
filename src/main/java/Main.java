import Simulation.GUIThread;

public class Main {
    public static void log(String message) {
        System.out.println(message);
    }

    public static void main(String[] args) {
        log("Ładowanie symulatora w toku...");
        GUIThread guiThread = GUIThread.getInstance();
        guiThread.start();
    }
}
