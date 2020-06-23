package application;

import java.awt.Dimension;
import java.awt.Toolkit;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import model.SoundManager;
import model.SoundManagerImpl;
import view.SceneManager;
import view.SceneManager.Scenes;
import view.SceneManager2;
import view.SceneManager2.Scenes2;

/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {

    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double MAX_HEIGHT = SCREEN_SIZE.getHeight() * 0.9;
    private static final double MAX_WIDTH = SCREEN_SIZE.getWidth() * 0.9;
    private static Stage primaryStage;
    private static SoundManager backgroundMusic = new SoundManagerImpl("src/main/resources/music/Funny-background-music-for-games.wav");;
//    private static Leaderboard lb = LeaderboardImpl.getLeaderboard();
//    private static TimerProva gm;
//    private static Player p1;
//    private static Player p2;
//    private static Player p3;
//    private static Player p4;
//    private static Player p5;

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
        setPrimaryStage(stage);
//        stage.setFullScreen(false);
        stage.setMaxWidth(MAX_WIDTH);
        stage.setMaxHeight(MAX_HEIGHT);
        stage.setResizable(false);
        stage.setTitle("UNItype - Typing and Spelling");
        stage.getIcons().add(new Image(Main.class.getResourceAsStream("/images/unicornIcon.png")));
        SceneManager.showScene(Scenes.MENU.getNewScene());
        stage.show();

//        gm = new TimerProva();
//        p1 = new PlayerImpl("p1", gm, 10);
//        lb.addPlayer(p1);
//        p2 = new PlayerImpl("p2", gm, 2);
//        lb.addPlayer(p2);
//        p3 = new PlayerImpl("p3", gm, 5);
//        lb.addPlayer(p3);
//        p4 = new PlayerImpl("p4", gm, 20);
//        lb.addPlayer(p4);
//        p5 = new PlayerImpl("p5", gm, 100);
//        lb.addPlayer(p5);
    }

    /**
     * 
     * @param args unused
     */
    public static void main(final String[] args) {
        launch();
    }

}
