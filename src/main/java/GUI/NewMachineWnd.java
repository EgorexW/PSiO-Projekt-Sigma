package GUI;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class NewMachineWnd {
    public static void open() {
        Runnable task = () -> {
            try {
                FXMLLoader loader = new FXMLLoader(NewMachineWnd.class.getResource("/GUI/newwindow-view.fxml"));
                Stage stage = new Stage();
                stage.setTitle("Zakup nowej maszyny");
                stage.setScene(new Scene(loader.load(), 400, 500));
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