package controllers;

import model.World;

public interface KeyListenerController {
    /**
     * 
     * @param world
     *      Where to activate the KeyListener
     */
    void initialize(World world);
}
