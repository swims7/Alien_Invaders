import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;

public class SpaceShip extends GameObject{
    private int pointValue;
    public SpaceShip(Image sprites, ActionPane actionPane) {
        super();
        setRandomPointValue();
        this.setImage(sprites);
        Rectangle2D view = new Rectangle2D(0, 0, 48, 21);
        this.setViewport(view);
        this.setScaleX(1.5);
        this.setScaleY(1.5);
        setParentWidth(actionPane.getPrefWidth());
        setParentHeight(actionPane.getPrefHeight());
        //top of screen
        this.setX(0);
        this.setY(30);
        //movement speed
        setSpeed(4.0);
        setDirections(0.0);
    }
    public void setRandomPointValue() {
        int[] values = {100, 200, 300};
        int index = (int)(Math.random()*3);
        pointValue = values[index];
    }
    public int getPointValue(){
        return pointValue;
    }
    public void move(){
        double newX = this.getX() + getSpeed();
        //stopingone the left and right side
        if (newX > getParentWidth()){
            newX = -50;
        }
        this.setX(newX);
    }
}
