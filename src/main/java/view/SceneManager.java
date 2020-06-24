package view;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.Objects;

import application.Main;
import controller.gui.GUISettingsController;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public final class SceneManager {

    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double MAX_HEIGHT = SCREEN_SIZE.getHeight();
    private static final double MAX_WIDTH = SCREEN_SIZE.getWidth();
    private static final double FULLSCREEN = 1.0;
    private static final double DEFAULT = 0.9;
    private static double dim = DEFAULT;
    private static Stage primaryStage;

    private SceneManager() { }

    public static void setPrimaryStage(final Stage stage) {
        primaryStage = stage;
    }

    /**
     * 
     * @param scene
     */
    public static void showScene(final Scene scene) {
        primaryStage.sizeToScene();
        primaryStage.setScene(scene);
        if (getActualScreenDim() == FULLSCREEN) {
            primaryStage.setX(0);
            primaryStage.setY(0);
        } 
//          Main.getPrimaryStage().setX((MAX_WIDTH - (MAX_WIDTH * getActualScreenDim())) / 2);
//          Main.getPrimaryStage().setY((MAX_HEIGHT - (MAX_HEIGHT * getActualScreenDim())) / 6);
//        }
//        Main.getPrimaryStage().setX((primScreenBounds.getWidth() - Main.getPrimaryStage().getWidth()) * 0.5);
//        Main.getPrimaryStage().setY((primScreenBounds.getHeight() - Main.getPrimaryStage().getHeight()) * 0.5);
//        Main.getPrimaryStage().setX(MAX_WIDTH - (MAX_WIDTH * getActualScreenDim()));
//        Main.getPrimaryStage().setY(MAX_HEIGHT - (MAX_HEIGHT * getActualScreenDim()));
//        (MAX_WIDTH - MAX_WIDTH * getActualScreenDim()) / 4
//        (MAX_HEIGHT - MAX_HEIGHT * getActualScreenDim()) / 6
    }

    /**
     * Sets the image to dynamically resize with its stage.
     * 
     * @param background
     *      the imageview to set as background
     */
    public static void setSceneBackground(final ImageView background) {
        final ImageView bg = Objects.requireNonNull(background, "You didn't give me any background image");
        bg.fitHeightProperty().bind(primaryStage.heightProperty());
        bg.fitWidthProperty().bind(primaryStage.widthProperty());
    }

    public static double getSceneHeight() {
        return MAX_HEIGHT * getActualScreenDim();
    }

    public static double getSceneWidth() {
        return MAX_WIDTH * getActualScreenDim();
    }

    private static double getActualScreenDim() {
        if (Scenes.SETTINGS.getController() != null) {
            GUISettingsController sc = Scenes.SETTINGS.getController();
            dim = sc.getScreenSizeDimensions();
        }
        return dim;
    }
}
