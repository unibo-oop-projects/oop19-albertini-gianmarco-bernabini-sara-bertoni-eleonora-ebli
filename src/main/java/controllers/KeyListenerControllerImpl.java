package controllers;

import application.Main;
import javafx.event.EventHandler;
import javafx.scene.input.KeyEvent;
import model.Character;

public class KeyListenerControllerImpl implements KeyListenerController{
    public void initialize(Character main) {
        Main.getPrimaryStage().getScene().setOnKeyPressed(new EventHandler<KeyEvent>() {
            public void handle(KeyEvent event) { 
                switch (event.getCode()) {
                    case ESCAPE: //pauseState(); 
                        break;
                    case SPACE: //changeActive(); 
                        break;
                    default: main.hit(event.getCode().getChar()); 
                        break;
                }
            }
       });
    }

}
