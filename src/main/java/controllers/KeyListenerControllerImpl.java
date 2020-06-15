package controllers;

import application.Main;
import javafx.event.EventHandler;
import javafx.scene.input.KeyEvent;
import model.World;

public class KeyListenerControllerImpl implements KeyListenerController {
    /**
     * 
     * @param world
     *      Where to activate the KeyListener
     */
    public final void initialize(final World world) {
        Main.getPrimaryStage().getScene().setOnKeyPressed(new EventHandler<KeyEvent>() {
            public void handle(final KeyEvent event) { 
                switch (event.getCode()) {
                    case ESCAPE: 
                        world.getGameState().pauseState();
                    break;
                    case SPACE: 
                        world.changeActive();
                    break;
                    default: {
                        world.getUnicorn().hit(event.getCode().getChar().charAt(0), world);
                        //world.getSoundManager().playSound("soundpath");
                    }
                        break;
                }
            }
       });
    }

}
