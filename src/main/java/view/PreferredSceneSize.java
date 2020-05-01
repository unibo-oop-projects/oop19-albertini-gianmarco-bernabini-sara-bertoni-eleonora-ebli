package view;

import java.awt.Dimension;
import java.awt.Toolkit;

public class PreferredSceneSize {

    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double SCENE_WIDTH = SCREEN_SIZE.getWidth() * 0.9;
    private static final double SCENE_HEIGHT = SCREEN_SIZE.getHeight() * 0.9;

    public static double getSceneWidth() {
        return SCENE_WIDTH;
    }
    public static double getSceneHeight() {
        return SCENE_HEIGHT;
    }
}
