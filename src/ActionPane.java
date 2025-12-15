//Sarayah Wims
//Comp167-002
//November 9, 2025
//This class is the actionPane class that inherits it is the game area for all movable objects, Commands will be here
import javafx.scene.image.Image;
import javafx.scene.layout.*;

public class ActionPane extends Pane {
    public ActionPane(){
        //size of game area
        this.setPrefSize(550, 600);

        //background
        Image background = new Image("file:images/space4.jpg");
        BackgroundImage backgroundImage = new BackgroundImage(
                background, BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT,
                new BackgroundSize(550, 600, false, false, false, false)
        );
        this.setBackground(new Background(backgroundImage));
    }
}
