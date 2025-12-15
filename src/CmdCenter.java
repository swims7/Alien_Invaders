//Sarayah Wims
//Comp167-002
//November 9, 2025
//This class represents the command center and its movement

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import java.io.FileInputStream;
//inherited from Game Object
public class CmdCenter extends GameObject {
    //projectile object
    private Projectile projectile;
    //Constructors
    public CmdCenter(ActionPane actionPane) {
        super();
        //set image - try to find it
        try{
            Image sprite = new Image(new FileInputStream("images/alienspritesheet.png"));
            this.setImage(sprite);
        }
        catch (java.io.FileNotFoundException ex) {
            System.err.println(ex.getMessage());
            System.exit(-1);
        }
        //set image section for command
        Rectangle2D view = new Rectangle2D(217, 16, 21, 15);
        this.setViewport(view);
        //scales
        this.setScaleX(1.5);
        this.setScaleY(1.5);
        //dimentions boundary checking
        setParentWidth(actionPane.getPrefWidth());
        setParentHeight(actionPane.getPrefHeight());
        //start postions
        this.setX(getParentWidth() / 2.0);
        this.setY(getParentHeight() - 40.0);
        //moement properties
        setSpeed(8.0);
        setDirections(0.0);
        projectile = null;
    }

    public void move(){
        //present postition
        double newX = this.getX();
        //right movement
        if (getDirections() == 0) {
            newX += getSpeed();
        }//left
        else if (getDirections() == 180) {
            newX -= getSpeed();
        }
        if (newX < 0) {
            newX = 0;
        }
        //so it doesn't go off the right side
        if (newX > getParentWidth() - this.getBoundsInParent().getWidth()){
            newX = getParentWidth() - this.getBoundsInParent().getWidth();
        }
        this.setX(newX);
    }
    //method so that the projectile can fire
    public void fireProjectile(ActionPane actionPane){
        if (projectile == null || projectile.getY() < -100){
            //projectile object
            projectile = new Projectile();
            //nboundaries
            projectile.setParentWidth(getParentWidth());       // FIXED
            projectile.setParentHeight(getParentHeight());     // FIXED
            //postion of projectile
            projectile.setX(this.getX() + this.getBoundsInParent().getWidth() / 2-2);
            projectile.setY(this.getY() - 10);
            //projectile is not in the pane
            actionPane.getChildren().add(projectile);
        }
    }
    //getter
    public Projectile getProjectile(){
        return projectile;
    }
}
