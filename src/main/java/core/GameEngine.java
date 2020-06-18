package core;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

import controllers.GUIGameOver1Controller;
import controllers.GUIPause1Controller;
import controllers.GUISettingsController;
import controllers.SceneManager;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import model.SoundManager;
import model.World;
import model.WorldImpl;
import view.GameBoard;

public class GameEngine {
    //
    // private static final double MS_PER_UPDATE = 1.0 / 60.0;
    // private static final double VAL = 1000000000.0;

    private World world;
    private AnimationTimer animTimerRender;
    private Thread timerThread;
    private Thread scoreThread;
    private SoundManager sound;
    private SoundManager music;
    private GUISettingsController guiSettings;
    private GUIGameOver1Controller guiOver;
    private GUIPause1Controller guiPause;

    public GameEngine() {
        this.world = new WorldImpl();
        guiSettings = new GUISettingsController();
        guiOver = new GUIGameOver1Controller(world);
        guiPause = new GUIPause1Controller(world);
    }

    /**
     * 
     * @return the current world
     */
    public World getWorld() {
        return world;
    }

    /**
     * 
     * @param world
     */
    public void setWorld(final World world) {
        this.world = world;
    }

    /**
     * 
     * @param score
     * @param timer
     * @param gameBoard
     */
    public void mainLoop(final Label score, final Label timer, final GameBoard gameBoard) {

        timerThread = new Thread(world.getTimer());
        timerThread.start();
        scoreThread = new Thread(world.getScore());
        scoreThread.start();

    //CONTROLLA E ATTIVA MUSICA/SUONO
//        if (guiSettings.isMusicSettings()) {
//            music.playLoopedMusic(null);
//        }
//        if (guiSettings.isSoundSettings()) {
//            sound.playSound(null);
//        }


        animTimerRender = new AnimationTimer() {
            @Override
            public void handle(final long now) {

                render(score, timer, gameBoard);
                world.update();

                try {
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
//                for(var i : world.getWordSet()) {
//                    System.out.println(i.getWord());
//                }
                

                if (world.getGameState().isGameOver()) {
                    world.getGameState().gameOverState();
                    animTimerRender.stop();
//                    try {
//                        FXMLLoader.load(getClass().getResource("src/main/resurces/layouts/gameOver2"));
//                    } catch (IOException e) {
//                        // TODO Auto-generated catch block
//                        e.printStackTrace();
//                    }
                    
//                    try {
//                        guiOver.initialize(new URL("src/main/resurces/layouts/gameOver2"), null);
//                    } catch (MalformedURLException e) {
//                        // TODO Auto-generated catch block
//                        e.printStackTrace();
//                    }


//                    try {
//                        SceneManager.loadScene("gameOver2");
//                    } catch (IOException e) {
//                        // TODO Auto-generated catch block
//                        e.printStackTrace();
//                    }

                }
//                if (world.getGameState().isPauseState()) {
//
//                        try {
//                            animTimerRender.wait();
//                        } catch (InterruptedException e) {
//                            // TODO Auto-generated catch block
//                            e.printStackTrace();
//                        }
//
//                }
//
//                if (world.getGameState().isWake()) {
//                    animTimerRender.notify();
//                }
            }
        };
        animTimerRender.start();

    }

    /**
     * 
     */
    private void render(final Label score, final Label timer, final GameBoard gameBoard) {
        world.getUnicorn().getLocation();
        score.setText(world.getScore().toString());
        timer.setText(world.getTimer().toString());
        gameBoard.refresh(world.getWordSet(), world.getUnicorn(),26.0, 100.0);
    }

}

// final ScoreImpl score = ScoreImpl.getScore();
// final GameTimerImpl timer = GameTimerImpl.getGameTimer();
// final Thread timerThread = new Thread(timer);
// timerThread.start();
// new Thread(() -> {
// while (timer.isRunning()) {
// if (!timer.isPaused()) {
// Platform.runLater(() -> {
// timerLbl.setText(timer.toString());
// scoreLbl.setText(score.toString());
// });
// try {
// Thread.sleep(100);
// } catch (InterruptedException e) {
// e.printStackTrace();
// }
// }
// }
// }).start();
