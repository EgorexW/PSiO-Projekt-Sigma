package Simulation;

import GUI.FarmerSim;
import GUI.MachinesManager;
import javafx.application.Application;

public class GUIThread extends SimThread {
    private static volatile GUIThread instance;

    public GUIThread() {
        log("Tworzę wątek GUI...");
    }

    public static GUIThread getInstance() {
        GUIThread result = instance;
        if (result == null) {
            synchronized (GUIThread.class) {
                if (instance == null) {
                    instance = new GUIThread();
                }
                return instance;
            }
        }
        return result;
    }

    @Override
    public void run() {
        try {
            super.run();
            Application.launch(FarmerSim.class);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            onThreadExit();
        }
    }
}
