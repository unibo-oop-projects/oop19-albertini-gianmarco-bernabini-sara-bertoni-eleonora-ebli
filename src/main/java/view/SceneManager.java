package view;

import java.awt.Dimension;
import java.awt.Toolkit;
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
        EXIT("exit1"),
        /**
         * 
         */
        GAME("game"),
        /**
         * 
         */
        GAMEOVER("gameOver2"),
        /**
         * 
         */
        LEADERBOARD("leaderboard2"),
        /**
         * 
         */
        MENU("menu"),
        /**
         * 
         */
        PAUSE("pause2"),
        /**
         * 
         */
        SETTINGS("settings");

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
            FXMLLoader loader;
            if (this.equals(SETTINGS) && this.loader != null) {
                loader = this.loader;
            } else {
                loader = getLoader(this.fileName);
                this.loader = loader;
            }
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
            if (getActualScreenDim() == FULLSCREEN) {
                return new Scene(root);
            } else {
                return new Scene(root, MAX_WIDTH * getActualScreenDim(), MAX_HEIGHT * getActualScreenDim());
            }
        }

        private FXMLLoader getLoader(final String s) {
            final String name = Objects.requireNonNull(s, "I can't load any scene if you don't give me the right name");
            return new FXMLLoader(ClassLoader.getSystemResource("layouts/" + name + ".fxml"));
        }

        private double getActualScreenDim() {
            if (Scenes.SETTINGS.getController() != null) {
                GUISettingsController sc = Scenes.SETTINGS.getController();
                dim = sc.getScreenSizeDimensions();
            }
            return dim;
        }
    }

    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double MAX_HEIGHT = SCREEN_SIZE.getHeight();
    private static final double MAX_WIDTH = SCREEN_SIZE.getWidth();
    private static final double DEFAULT = 0.9;
    private static final double FULLSCREEN = 1.0;
    private static double dim = DEFAULT;

    private SceneManager() { }

    public static double getMaxHeight() {
        return MAX_HEIGHT;
    }

    public static double getMaxWidth() {
        return MAX_WIDTH;
    }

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
