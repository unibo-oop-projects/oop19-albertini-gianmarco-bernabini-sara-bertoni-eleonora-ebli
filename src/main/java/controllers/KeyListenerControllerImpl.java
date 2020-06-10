package controllers;

import application.Main;
import javafx.event.EventHandler;
import javafx.scene.input.KeyEvent;
import model.Character;
import model.World;

public class KeyListenerControllerImpl implements KeyListenerController{
    public void initialize(World world) {
        Main.getPrimaryStage().getScene().setOnKeyPressed(new EventHandler<KeyEvent>() {
            public void handle(KeyEvent event) { 
                switch (event.getCode()) {
                    case ESCAPE: world.getGameState().pauseState(); 
                        break;
                    case SPACE: world.changeActive();
                        break;
                    default: world.getUnicorn().main.hit(event.getCode().getChar()); 
                        break;
                }
            }
       });
    }

}
