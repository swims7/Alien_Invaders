//Sarayah Wims
//Comp167-002
//November 12, 2025

import javafx.scene.image.Image;
import javafx.geometry.Rectangle2D;

public class Alien extends Invader {
    private int alienType;
    private Rectangle2D[] viewportRects;
    private int currentImage;
    private ActionPane actionPane;

    public Alien(ActionPane actionPane, Image sprites, int alienType) {
        super();
        this.actionPane = actionPane;
        this.alienType = alienType;
        this.setImage(sprites);
        viewportRects = new Rectangle2D[2];
        if (alienType == 1) {
            viewportRects[0] = new Rectangle2D(0, 32, 24, 16);
            viewportRects[1] = new Rectangle2D(25, 32, 24, 16);
            setPointValue(10);
        }
        else if (alienType == 2) {
            viewportRects[0] = new Rectangle2D(0, 48, 24, 16);
            viewportRects[1] = new Rectangle2D(25, 48, 24, 16);
            setPointValue(20);
        }
        else if (alienType == 3) {
            viewportRects[0] = new Rectangle2D(0, 64, 24, 16);
            viewportRects[1] = new Rectangle2D(25, 64, 24, 16);
            setPointValue(40);
        }
        currentImage = 0;
        this.setViewport(viewportRects[currentImage]);
        setSpeed(2.0);
        setDirections(0.0);
    }
    public void toggleImage() {
        currentImage = (currentImage == 0 ? 1 : 0);
        this.setViewport(viewportRects[currentImage]);
    }

    public void move() {
        double newX = this.getX() + getSpeed();

        this.setX(newX);
    }
}
