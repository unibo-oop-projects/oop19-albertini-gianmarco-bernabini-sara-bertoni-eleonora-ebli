package core;
 
 import java.io.IOException;
 import java.util.HashMap;
 import java.util.Map;
 import controllers.GUIPause1Controller;
 import controllers.GUIPause1Controller.GameStatus;
 import controllers.SceneManager;
 import javafx.animation.AnimationTimer;
 import javafx.scene.control.Label;
 import javafx.util.Pair;
 import model.world_state.World;
 import model.world_state.WorldImpl;
 import view.GameBoard;
 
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
         world.getBackgroundMusic().loop();
 
         animTimerRender = new AnimationTimer() {
 
             @Override
             public void handle(final long now) {
 
                 render(score, timer, gameBoard);
                  if (world.isWordSetPause()) {
                      try {
                        Thread.sleep(SLEEP);
                    } catch (InterruptedException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                      world.setWordSetPause(false);
                  }
                 world.update();
 
                 if (world.getGameState().isGameOver()) {
                    world.getBackgroundMusic().stop();
 
                    try {
                         SceneManager.showScene("gameOver2");
                     } catch (IOException e) {
                         e.printStackTrace();
                     }
                    threadControl();
                 }
 
                 if (world.getGameState().isPauseState()) {
                     world.getBackgroundMusic().stop();
                     threadControl();

                    GUIPause1Controller pause = null;
                    try {
                        pause = SceneManager.showSceneAndGetController("pause2");
                    } catch (IOException e) {
                        e.printStackTrace();
                   }
 
                 /* if (pause != null && pause.getGameStatus() == GameStatus.OVER) {
                         threadControl();

                     } else */ if (pause != null && pause.getGameStatus() == GameStatus.RUN) {
                             restart();
//                           world.getGameState().setPause(false);
//                           animTimerRender.start();
//                           timerThread.start();
//                           scoreThread.start();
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
     
     private void restart() {
         world.getGameState().setPause(false);
         animTimerRender.start();
         timerThread.start();
         scoreThread.start();
     }
 
 }