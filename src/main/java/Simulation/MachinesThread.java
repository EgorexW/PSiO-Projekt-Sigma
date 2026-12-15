package Simulation;

import GUI.MachinesManager;

public class MachinesThread extends SimThread {
    private static volatile MachinesThread instance;

    public MachinesThread() {
        log("Tworzę wątek managera maszyn...");
    }

    public static MachinesThread getInstance() {
        MachinesThread result = instance;
        if (result == null) {
            synchronized (GUIThread.class) {
                if (instance == null) {
                    instance = new MachinesThread();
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
            MachinesManager.open();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            onThreadExit();
        }

    }


}
