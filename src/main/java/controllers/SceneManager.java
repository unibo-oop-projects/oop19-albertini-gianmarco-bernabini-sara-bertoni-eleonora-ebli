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

    enum SceneName {
        EXIT("exit1"),
        GAME("game"),
        GAMEOVER("gameOver2"),
        LEADERBOARD("leaderboard2"),
        MENU("menu"),
        PAUSE("pause2"),
        SETTINGS("settings");

        private String name;

        SceneName(final String s) {
            this.name = s;
        }

        public String getName() {
            return name;
        }
    }

    private static Stage stage = Main.getPrimaryStage();
    private static Scene settingsScene;
    private static Scene gameScene;

    private SceneManager() { }

    /**
     * Loads an fxml file, then creates the scene and finally shows it.
     * 
     * @param s
     *      the name of the fxml file
     * @throws IOException
     *      if the name of the fxml is wrong
     */
    public static void showScene(final String s) throws IOException {
        if (s.equals("settings") && settingsScene != null) {
            stage.setScene(settingsScene);
        } else if (s.equals("game") && gameScene != null) {
            stage.setScene(gameScene);
        } else {
            loadScene(getLoader(s), s);
        }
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

    /**
     * 
     * @param <T>
     * @param s
     * @return
     * @throws IOException
     */
    public static <T> T showSceneAndGetController(final String s) throws IOException {
        FXMLLoader loader = getLoader(s);
        loadScene(loader, s);
        return loader.getController();
    }

    private static FXMLLoader getLoader(final String s) throws IOException {
        final String name = Objects.requireNonNull(s, "I can't load any scene if you don't give me the right name");
        return new FXMLLoader(ClassLoader.getSystemResource("layouts/" + name + ".fxml"));
    }

    private static void loadScene(final FXMLLoader loader, final String s) throws IOException {
        Parent root = loader.load();
        final Scene scene = new Scene(root, stage.getMinWidth(), stage.getMinHeight());
        if (s.equals("settings")) {
            settingsScene = scene;
        } else if (s.equals("game")) {
            gameScene = scene;
        }
        stage.setScene(scene);
    }
}
