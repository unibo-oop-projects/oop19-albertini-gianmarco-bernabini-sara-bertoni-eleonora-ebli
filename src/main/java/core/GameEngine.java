package core;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import controllers.GUIGameOver1Controller;
import controllers.GUIPause1Controller;
import controllers.GUISettingsController;
import controllers.SceneManager;
import javafx.animation.AnimationTimer;
import javafx.scene.control.Label;
import javafx.util.Pair;
import model.SoundManager;
import model.World;
import model.WorldImpl;
import view.GameBoard;

public class GameEngine {

    private static final double RANGE = 26.0;
    private static final long SLEEP = 30;

    private World world;
    private AnimationTimer animTimerRender;
    private Thread timerThread;
    private Thread scoreThread;
    private SoundManager sound;
    private SoundManager music;

    public GameEngine() {
        this.world = new WorldImpl();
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

        // // CONTROLLA E ATTIVA MUSICA/SUONO
        // if (guiSettings.isMusicSettings()) {
        // music.playLoopedMusic("src/main/resources/music/provaAudio.wav");
        // }
        // if (guiSettings.isSoundSettings()) {
        // sound.playSound(null);
        // }

        animTimerRender = new AnimationTimer() {
            @Override
            public void handle(final long now) {

                render(score, timer, gameBoard);
                world.update();

                try {
                    Thread.sleep(SLEEP);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                // for(var i : world.getWordSet()) {
                // System.out.println(i.getWord());
                // }

                if (world.getGameState().isGameOver()) {

                    animTimerRender.stop();
                    world.getGameState().gameOverState();
                    timerThread.interrupt();
                    scoreThread.interrupt();

                    try {
                        SceneManager.loadScene("gameOver2");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                }
//                if (world.getGameState().isPauseState()) {
//                    animTimerRender.stop();
//
//                    try {
//                        SceneManager.loadScene("pause2");
//                    } catch (IOException e) {
//                        e.printStackTrace();
//                    }
//
//                }

                // if (world.getGameState().isWake()) {
                // animTimerRender.start();
                // try {
                // SceneManager.loadScene("game");
                // } catch (IOException e) {
                // e.printStackTrace();
                // }
                // }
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
        gameBoard.refresh(this.mappingSet(), world.getUnicorn().getLocation(), RANGE, 100.0);
    }

    /**
     * 
     * @return a map containing : in the key the position of the word Pair<double, double> ,
     * in the value a Pair<String,Boolean> the word string and the boolean saying if the word is active or not.
     */
    private Map<Pair<Double, Double>, Pair<String, Boolean>> mappingSet() {
        Map<Pair<Double, Double>, Pair<String, Boolean>> map = new HashMap<>();
        for (var i : world.getWordSet()) {
            map.put(i.getPosition(), new Pair<>(i.getWord(), i.isActive()));
        }
        return map;
    }

}
