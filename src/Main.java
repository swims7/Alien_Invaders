import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    public void start(Stage stage) {
        ActionPane ap = new ActionPane();
        Scene scene = new Scene(ap, 550, 600);
        GamePane gp = new GamePane(scene);
        scene.setRoot(gp);
        stage.setScene(scene);
        stage.setTitle("Alien Invaders");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
