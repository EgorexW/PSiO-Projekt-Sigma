package GUI;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MachinesManagerWnd {
    public static void open() {
        Runnable task = () -> {
            try {
                FXMLLoader loader = new FXMLLoader(MachinesManagerWnd.class.getResource("/GUI/machinesmanager-view.fxml"));
                Stage stage = new Stage();
                stage.setTitle("Zarządzanie maszynami");
                stage.setScene(new Scene(loader.load(), 700, 500));
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        };

        if (Platform.isFxApplicationThread()) {
            task.run();
        } else {
            Platform.runLater(task);
        }
    }
}