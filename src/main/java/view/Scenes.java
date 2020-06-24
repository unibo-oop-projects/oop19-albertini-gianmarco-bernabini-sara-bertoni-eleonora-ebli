package view;

import java.io.IOException;
import java.util.Objects;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

public enum Scenes {

    /**
     * 
     */
    EXIT("exit"),
    /**
     * 
     */
    GAME("game"),
    /**
     * 
     */
    GAMEOVER("gameOver1"),
    /**
     * 
     */
    LEADERBOARD("leaderboard"),
    /**
     * 
     */
    MENU("menu"),
    /**
     * 
     */
    PAUSE("pause"),
    /**
     * 
     */
    SETTINGS("settings"),
    /**
     * 
     */
    TUTORIAL("tutorial");

    private final String fileName;
    private FXMLLoader loader;
    private Scene scene;

    Scenes(final String fileName) {
        this.fileName = fileName;
    }

    public Scene getOldScene() {
        return this.scene;
    }

    public Scene getNewScene() {
        FXMLLoader loader = getLoader(this.fileName);
        this.loader = loader;
        Scene s = loadScene(loader);
        this.scene = s;
        return s;
    }

    /**
     * 
     * @param <T>
     *      the type of the controller
     * @return the controller associated with the root object
     */
    public <T> T getController() {
        if (this.loader != null) {
            return this.loader.getController();
        } else {
            this.loader = getLoader(this.fileName);
            return this.loader.getController();
        }
    }

    private Scene loadScene(final FXMLLoader loader) {
        Parent root = null;
        try {
            root = loader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new Scene(root, SceneManager.getSceneWidth(), SceneManager.getSceneHeight());
    }

    private FXMLLoader getLoader(final String s) {
        final String name = Objects.requireNonNull(s, "I can't load any scene if you don't give me the right name");
        return new FXMLLoader(ClassLoader.getSystemResource("layouts/" + name + ".fxml"));
    }
}
