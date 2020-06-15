package controllers;

import java.io.IOException;
import java.util.Objects;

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
public final class SceneManager {

    private static Stage stage = Main.getPrimaryStage();
    private static final double SCENE_WIDTH = stage.getMinWidth();
    private static final double SCENE_HEIGHT = stage.getMinHeight();

    private SceneManager() { }

    /**
     * Loads an fxml file, then creates the scene and finally shows it.
     * 
     * @param s
     *      the name of the fxml file
     * @throws IOException
     *      if the name of the fxml is wrong
     */
    public static void loadScene(final String s) throws IOException {
        final String name = Objects.requireNonNull(s, "I can't load any scene if you don't give me the right name");
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/" + name + ".fxml"));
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
    public static void setSceneBackground(final ImageView background) {
        final ImageView bg = Objects.requireNonNull(background, "You didn't give me any background image");
        bg.fitHeightProperty().bind(stage.heightProperty());
        bg.fitWidthProperty().bind(stage.widthProperty());
    }
}
