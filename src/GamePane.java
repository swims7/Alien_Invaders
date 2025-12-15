//Sarayah Wims
//Comp167-002
//November 9, 2025
//this is where all the work come into effect the command center the game timer , the control pane , the stauts pane
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import java.io.FileInputStream;

public class GamePane extends BorderPane {
    private ActionPane actionPane;
    private CmdCenter cmdCenter;
    private AnimationTimer gameTimer;
    private SpaceShip spaceShip;
    private long lastLauchTime;
    private long nextLauchDelay;
    private StatusPane statusPane;
    private ControlPane controlPane;

    public GamePane(Scene scene) {
        actionPane = new ActionPane();
        this.setCenter(actionPane);

        cmdCenter = new CmdCenter(actionPane);
        actionPane.getChildren().add(cmdCenter);

        statusPane = new StatusPane();
        controlPane = new ControlPane();
        this.setTop(statusPane);
        this.setBottom(controlPane);

        controlPane.getStartBtn().setOnAction(e -> gameTimer.start());

        controlPane.getRestartBtn().setOnAction(e -> {
            if (cmdCenter.getProjectile() != null) {
                actionPane.getChildren().remove(cmdCenter.getProjectile());
                cmdCenter.getProjectile().setY(-2000);
            }
            if (spaceShip != null) {
                actionPane.getChildren().remove(spaceShip);
                spaceShip = null;
            }
            statusPane.resetPoints();
        });

        controlPane.getExitBtn().setOnAction(e -> {
            System.exit(0);
        });

        Image spriteSheet;

        try {
            spriteSheet = new Image(new FileInputStream("images/alienspritesheet.png"));
        } catch (Exception e) {
            return;
        }

        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case LEFT:  cmdCenter.setDirections(180); cmdCenter.move(); break;
                case RIGHT: cmdCenter.setDirections(0);   cmdCenter.move(); break;
                case SPACE: cmdCenter.fireProjectile(actionPane); break;
            }
        });

        lastLauchTime = System.nanoTime();
        nextLauchDelay = getRandomDelay();

        gameTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (cmdCenter.getProjectile() != null)
                    cmdCenter.getProjectile().move();

                if (spaceShip == null) {
                    if ((now - lastLauchTime) > nextLauchDelay) {
                        spaceShip = new SpaceShip(spriteSheet, actionPane);
                        actionPane.getChildren().add(spaceShip);
                    }
                }

                if (spaceShip != null) {
                    spaceShip.move();
                    checkCollision();
                }
            }
        };

        gameTimer.start();
    }

    private long getRandomDelay() {
        int sec = (int)(Math.random() * 21) + 5;
        return sec * 1_000_000_000L;
    }

    private void checkCollision() {
        if (cmdCenter.getProjectile() == null || spaceShip == null)
            return;

        if (cmdCenter.getProjectile().getBoundsInParent().intersects(
                spaceShip.getBoundsInParent())) {

            statusPane.addPoints(spaceShip.getPointValue());   // FIXED ORDER

            actionPane.getChildren().remove(spaceShip);
            actionPane.getChildren().remove(cmdCenter.getProjectile());
            spaceShip = null;
            cmdCenter.getProjectile().setY(-2000);

            lastLauchTime = System.nanoTime();
            nextLauchDelay = getRandomDelay();
        }
    }
}
