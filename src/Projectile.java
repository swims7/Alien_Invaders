//Sarayah Wims
//Comp167-002
//November 9, 2025

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Projectile extends GameObject{
    public Projectile(){
        super();
        this.setFitWidth(3);
        this.setFitHeight(12);
        this.setSmooth(true);
        setDirections(270);
        setSpeed(10.0);
    }
    public void move () {
        //movement formula - provided
        double newX = this.getX() + getSpeed() * Math.cos(Math.toRadians(getDirections()));
        double newY = this.getY() + this.getSpeed() * Math.sin(Math.toRadians(this.getDirections()));
        this.setX(newX);
        this.setY(newY);
        if (newY < -20) {
            this.setY(-2000);
        }
    }
}
