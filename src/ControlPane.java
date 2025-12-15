//Sarayah Wims
//Comp167-002
//November 14, 2025

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class ControlPane extends HBox {

    Button startBtn;
    Button restartBtn;
    Button exitBtn;

    public ControlPane() {
        this.setPadding(new Insets(10));

        startBtn = new Button("Start");
        restartBtn = new Button("Restart");
        exitBtn = new Button("Exit");

        this.getChildren().addAll(startBtn, restartBtn, exitBtn);
    }

    public Button getStartBtn() { return startBtn; }
    public Button getRestartBtn() { return restartBtn; }
    public Button getExitBtn() { return exitBtn; }
}
