package core;

 import java.util.HashMap;
 import java.util.Map;

import application.Main;
import controllers.GUIGameOver1Controller;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.scene.control.Label;
import javafx.stage.WindowEvent;
import javafx.util.Pair;
import model.components.GameTimer;
import model.components.GameTimerImpl;
import model.components.Score;
import model.components.ScoreImpl;
import model.world_state.World;
 import model.world_state.WorldImpl;
 import view.GameBoard;
import view.SceneManager;
import view.SceneManager.Scenes;
 
 public class GameEngine {
 
     private static final double RANGE = 26.0;
     private static final long SLEEP = 2000;
 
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
         world.getBackgroundMusic().loop();// va nel menu
 
         animTimerRender = new AnimationTimer() {
 
             @Override
             public void handle(final long now) {
 
                 render(score, timer, gameBoard);
                  if (world.isWordSetPause()) {
                      try {
                        Thread.sleep(SLEEP);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                      world.setWordSetPause(false);
                  }
                 world.update();
 
                 if (world.getGameState().isPauseState()) {
                     SceneManager.showScene(Scenes.PAUSE);
                     animTimerRender.stop();
                     timerThread.interrupt();
                     scoreThread.interrupt();

                 }

                 if (world.getGameState().isGameOver()) {
                   SceneManager.showScene(Scenes.GAMEOVER);
                   GUIGameOver1Controller controller = Scenes.GAMEOVER.getController();
                   controller.setLabel();
                    world.getGameState().gameOverState(); 
                    animTimerRender.stop();
                    timerThread.interrupt();
                    scoreThread.interrupt();

                 }
             }
         };
         animTimerRender.start();
         
         Main.getPrimaryStage().setOnCloseRequest(new EventHandler<WindowEvent>() {
             @Override
             public void handle(final WindowEvent t) {
                 Platform.exit();
                 System.exit(0);
             }
         });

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

     /**
      * 
      */
     public void restart() {
         world.getBackgroundMusic().loop();
         world.getGameState().setPause(false);
         animTimerRender.start();
         timerThread = new Thread(world.getTimer());
         timerThread.start();
         scoreThread = new Thread(world.getScore());
         scoreThread.start();
     }

     /**
      * 
      */
     public void reTry() {
         world.getBackgroundMusic().loop();
         world.getGameState().setPause(false);
         world.getDiff().reset();
         world.getGameState().gameOverState();
         animTimerRender.start();
         timerThread = new Thread(world.getTimer());
         timerThread.start();
         scoreThread = new Thread(world.getScore());
         scoreThread.start();
     }
     
     /**
      * @return a
      */
     public int getThisGameScore() {
         return ScoreImpl.getScore().getGlobalScore();
         
     }
     
     /**
      * @return b
      */
     public GameTimerImpl getThisGameTimer() {
         return GameTimerImpl.getGameTimer();
     }
 }