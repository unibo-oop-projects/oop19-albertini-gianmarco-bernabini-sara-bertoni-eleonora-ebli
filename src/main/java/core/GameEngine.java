package core;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import application.Main;
import controllers.GUIPause1Controller;
import controllers.GUIPause1Controller.GameStatus;
import controllers.SceneManager;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.util.Pair;
import model.word.Word;
import model.world_state.World;
import model.world_state.WorldImpl;
import view.GameBoard;

public class GameEngine {

    private static final double RANGE = 26.0;
    private static final long SLEEP = 30;

    private World world;
    private AnimationTimer animTimerRender;
    private Thread timerThread;
    private Thread scoreThread;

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
        world.getBackgroundMusic().loop();

        animTimerRender = new AnimationTimer() {

            @Override
            public void handle(final long now) {

                try {
                    Thread.sleep(SLEEP);
                  } catch (InterruptedException e) {
                    e.printStackTrace();
                  }

                render(score, timer, gameBoard);
                world.update();

                if (world.getGameState().isGameOver()) {
                   System.out.println(world.getScore().toString());
                   System.out.println(world.getTimer().toString());
                   world.getBackgroundMusic().stop();
                   threadControl();

                   try {
                        SceneManager.showScene("gameOver2");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if (world.getGameState().isPauseState()) {
                    world.getBackgroundMusic().stop();
                    threadControl();
                    final Set<Word> pauseSet = world.getWordSet();

//                    final FXMLLoader loader = new FXMLLoader(ClassLoader.getSystemResource("layouts/pause2.fxml"));
//                    Parent root = null;
//                    try {
//                        root = loader.load();
//                      } catch (IOException e) {
//                        e.printStackTrace();
//                      }
//                    final  Scene scene = new Scene(root);
//                    Main.getPrimaryStage().setScene(scene);
//                    final GUIPause1Controller pause =  loader.getController();
                    GUIPause1Controller pause = null;
                    try {
                        pause = SceneManager.showSceneAndGetController("pause2");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                    if (pause != null && pause.getGameStatus() == GameStatus.OVER) {
                        threadControl();
                     } else if (pause != null && pause.getGameStatus() == GameStatus.RUN) {
                          world.getGameState().setPause(false);
                          world.setWordSet(pauseSet);
                          timerThread.start();
                          scoreThread.start();
                      }
                }
            }
        };
        animTimerRender.start();
    }

    /**
     * This method draw the game in order to show what changed.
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
        final Map<Pair<Double, Double>, Pair<String, Boolean>> map = new HashMap<>();
        for (var i : world.getWordSet()) {
            map.put(i.getPosition(), new Pair<>(i.getWord(), i.isActive()));
        }
        return map;
    }

    private void threadControl() {
        animTimerRender.stop();
        world.getGameState().gameOverState();
        timerThread.interrupt();
        scoreThread.interrupt();
    }

}
