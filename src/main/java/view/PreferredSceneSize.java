package view;

import java.awt.Dimension;
import java.awt.Toolkit;

/**
 * 
 * Static class that ?? the preferred size for a scene.
 *
 */
public class PreferredSceneSize {

    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double SCENE_WIDTH = SCREEN_SIZE.getWidth() * 0.9;
    private static final double SCENE_HEIGHT = SCREEN_SIZE.getHeight() * 0.9;

    /**
     * Returns the preferred width for a scene.
     * 
     * @return the scene preferred width
     */
    public static double getSceneWidth() {
        return SCENE_WIDTH;
    }

    /**
     * Returns the preferred height for a scene.
     * 
     * @return the scene preferred height
     */
    public static double getSceneHeight() {
        return SCENE_HEIGHT;
    }
}
