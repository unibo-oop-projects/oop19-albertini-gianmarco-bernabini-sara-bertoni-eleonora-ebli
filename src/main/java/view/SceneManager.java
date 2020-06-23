package view;

import java.io.IOException;
import java.util.Objects;

import application.Main;
import controller.gui.GUISettingsControllerImpl;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public final class SceneManager {

    public enum Scenes {

        /**
         * 
         */
        EXIT("exit1", getLoader("exit1"), null),
        /**
         * 
         */
        GAME("game", getLoader("game"), null),
        /**
         * 
         */
        GAMEOVER("gameOver2", getLoader("gameOver2"), null),
        /**
         * 
         */
        LEADERBOARD("leaderboard2", getLoader("leaderboard2"), null),
        /**
         * 
         */
        MENU("menu", getLoader("menu"), null),
        /**
         * 
         */
        PAUSE("pause2", getLoader("pause2"), null),
        /**
         * 
         */
        SETTINGS("settings", getLoader("settings"), null);

        private final String fileName;
        private FXMLLoader loader;
        private Scene scene;

        Scenes(final String fileName, final FXMLLoader loader, final Scene scene) {
            this.fileName = fileName;
            this.loader = loader;
            this.scene = loadScene(loader);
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
            return loader.getController();
        }

        private static Scene loadScene(final FXMLLoader loader) {
            Parent root = null;
            try {
                root = loader.load();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return new Scene(root, Main.getPrimaryStage().getMaxWidth(), Main.getPrimaryStage().getMaxHeight());
        }

        private static FXMLLoader getLoader(final String s) {
            final String name = Objects.requireNonNull(s, "I can't load any scene if you don't give me the right name");
            return new FXMLLoader(ClassLoader.getSystemResource("layouts/" + name + ".fxml"));
        }
    }

//    private static int pippo;
    private SceneManager() { }

    /**
     * 
     * @param scene
     */
    public static void showScene(final Scene scene) {
        Main.getPrimaryStage().sizeToScene();
        Main.getPrimaryStage().setScene(scene);
    }

    /**
     * Sets the image to dynamically resize with its stage.
     * 
     * @param background
     *      the imageview to set as background
     */
    public static void setSceneBackground(final ImageView background) {
        final ImageView bg = Objects.requireNonNull(background, "You didn't give me any background image");
        bg.fitHeightProperty().bind(Main.getPrimaryStage().heightProperty());
        bg.fitWidthProperty().bind(Main.getPrimaryStage().widthProperty());
    }
}
