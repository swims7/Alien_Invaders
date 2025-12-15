//Sarayah Wims
//Comp167-002
//November 12, 2025
//for the invaders
public abstract class Invader extends GameObject{
    private int pointValue;
    public Invader(){
        super();
    }
    //getter and setters
    public int getPointValue() {
        return pointValue;
    }

    public void setPointValue(int pointValue) {
        this.pointValue = pointValue;
    }


}

