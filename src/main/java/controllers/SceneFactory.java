package controllers;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.io.IOException;

import application.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

/**
 * 
 * Builds a scene.
 *
 */
public final class SceneFactory {

    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double SCENE_WIDTH = SCREEN_SIZE.getWidth() * 0.9;
    private static final double SCENE_HEIGHT = SCREEN_SIZE.getHeight() * 0.9;
    private static Stage stage = Main.getPrimaryStage();

    private SceneFactory() { }

    /**
     * Loads an fxml file, then creates the scene and finally shows it.
     * 
     * @param s
     *      the name of the fxml file
     * @throws IOException
     *      if the name of the fxml is wrong
     */
    public static void createScene(final String s) throws IOException {
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/" + s + ".fxml"));
        final Scene scene = new Scene(root, SCENE_WIDTH, SCENE_HEIGHT);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Sets the image to dynamically resize with its stage.
     * 
     * @param background
     *      the imageview to set as background
     */
    public static void setBackground(final ImageView background) {
        background.fitHeightProperty().bind(stage.heightProperty());
        background.fitWidthProperty().bind(stage.widthProperty());
    }
}
