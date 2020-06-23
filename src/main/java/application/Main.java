package application;

import java.awt.Dimension;
import java.awt.Toolkit;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import model.SoundManager;
import model.SoundManagerImpl;
import view.SceneManager;
import view.SceneManager.Scenes;

/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {

    private static Stage primaryStage;
    private static SoundManager backgroundMusic = new SoundManagerImpl("src/main/resources/music/Funny-background-music-for-games.wav");

    /**
     * 
     * @return the primary stage
     */
    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    /**
     * Sets the primary stage.
     * 
     * @param stage to set
     */
    public static void setPrimaryStage(final Stage stage) {
        primaryStage = stage;
    }

    public static SoundManager getBackgroundMusic() {
        return backgroundMusic;
    }

    @Override
    public void start(final Stage stage) throws Exception {
        stage.initStyle(StageStyle.UTILITY);
        setPrimaryStage(stage);
        stage.setMaxWidth(SceneManager.getMaxWidth());
        stage.setMaxHeight(SceneManager.getMaxHeight());
        stage.setResizable(false);
        stage.setTitle("UNItype - Typing and Spelling");
        stage.getIcons().add(new Image(Main.class.getResourceAsStream("/images/unicornIcon.png")));
        SceneManager.showScene(Scenes.MENU.getNewScene());
        stage.show();
        backgroundMusic.loop();
    }

    /**
     * 
     * @param args unused
     */
    public static void main(final String[] args) {
        launch();
    }

}
