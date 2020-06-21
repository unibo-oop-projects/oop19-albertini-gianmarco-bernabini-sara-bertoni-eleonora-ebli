package view;

import java.io.IOException;
import java.util.Objects;

import application.Main;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;

public class SceneManager {

    public enum Scenes {

        /**
         * 
         */
        EXIT(getLoader("exit1"), null),
        /**
         * 
         */
        GAME(getLoader("game"), null),
        /**
         * 
         */
        GAMEOVER(getLoader("gameOver2"), null),
        /**
         * 
         */
        LEADERBOARD(getLoader("leaderboard2"), null),
        /**
         * 
         */
        MENU(getLoader("menu"), null),
        /**
         * 
         */
        PAUSE(getLoader("pause2"), null),
        /**
         * 
         */
        SETTINGS(getLoader("settings"), null);

        private FXMLLoader loader;
        private Scene scene;

        Scenes(final FXMLLoader loader, final Scene scene) {
            this.loader = loader;
            this.scene = loadScene(loader);
        }

        public Scene getScene() {
            return this.scene;
        }

        /**
         */
        public void setScene(final Scene scene) {
            this.scene = scene;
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
            return new Scene(root, Main.getPrimaryStage().getMinWidth(), Main.getPrimaryStage().getMinHeight());
        }

        private static FXMLLoader getLoader(final String s) {
            final String name = Objects.requireNonNull(s, "I can't load any scene if you don't give me the right name");
            return new FXMLLoader(ClassLoader.getSystemResource("layouts/" + name + ".fxml"));
        }
    }

    private SceneManager() { }

    /**
     * 
     * @param scene
     */
    public static void showScene(final Scenes scene) {
        Main.getPrimaryStage().setScene(scene.getScene());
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
