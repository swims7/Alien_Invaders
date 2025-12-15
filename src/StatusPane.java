//Sarayah Wims
//Comp167-002
//November 14, 2025

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class StatusPane extends HBox {
    private Label pointsLabel;
    private int points;

    public StatusPane() {
        points = 0;
        pointsLabel = new Label("Points: 0");
        this.setPadding(new Insets(10));
        this.getChildren().add(pointsLabel);
    }
    public void addPoints(int p) {
        points += p;
        pointsLabel.setText("Points: " + points);
    }
    public void resetPoints() {
        points = 0;
        pointsLabel.setText("Points: 0");
    }
}
