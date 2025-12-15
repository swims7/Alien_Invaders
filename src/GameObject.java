//Sarayah Wims
//Novemver 9, 2025
//Comp 167-002
//This is an abstract class named GameObject, which inherits from ImageView class and it implements the interface Movable
import javafx.scene.image.ImageView;

public abstract class GameObject extends ImageView implements Movable {
    //variables
    private double direction;
    private double speed;
    private double parentWidth;
    private double parentHeight;
    //no arg constructor
    public GameObject(){
        super();
    }
    //constructor
    public GameObject(double direction, double speed, double parentWidth, double parentHeight) {
        this.direction = direction;
        this.speed = speed;
        this.parentWidth = parentWidth;
        this.parentHeight = parentHeight;
    }

    //getters and setters
    public double getDirections() {
        return direction;
    }

    public void setDirections(double direction) {
        this.direction = direction;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getParentWidth() {
        return parentWidth;
    }

    public void setParentWidth(double pWidth) {
        this.parentWidth = pWidth;
    }

    public double getParentHeight() {
        return parentHeight;
    }

    public void setParentHeight(double pHeight) {
        this.parentHeight = pHeight;
    }
    public abstract void move();
}
