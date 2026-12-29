import controller.PredmetController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.PredmetView;

public class PredmetApp extends Application {
    @Override
    public void start(Stage stage) {
        PredmetView view = new PredmetView();
        new PredmetController(view);
        stage.setTitle("Unos predmeta");
        stage.setScene(new Scene(view, 460, 300));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
