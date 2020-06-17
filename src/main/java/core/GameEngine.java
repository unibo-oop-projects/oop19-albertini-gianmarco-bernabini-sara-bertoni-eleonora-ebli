package core;

import javafx.animation.AnimationTimer;
import javafx.scene.control.Label;
import model.World;
import model.WorldImpl;
import view.GameBoard;

public class GameEngine {
//
//    private static final double MS_PER_UPDATE = 1.0 / 60.0;
//    private static final double VAL = 1000000000.0;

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

    // vedi se va cancellato!!!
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
        
       timerThread= new Thread(world.getTimer());
       timerThread.start();
       scoreThread = new Thread(world.getScore());
       scoreThread.start();
       
        animTimerRender = new AnimationTimer() {
            @Override
            public void handle(final long now) {

                   render(score, timer, gameBoard);
                   world.update();
                   System.out.println("fa update");
                   
                   try {
                       Thread.sleep(30);
                   } catch (InterruptedException e) {
                       // TODO Auto-generated catch block
                       e.printStackTrace();
                   }
            }
           
        };
        animTimerRender.start();

    }

    /**
     * 
     */
    private void render(final Label score, final Label timer, final GameBoard gameBoard) {
        // ridisegna tutto...
       // world.getUnicorn().getLocation();
        score.setText(world.getScore().toString());
        timer.setText(world.getTimer().toString());
        gameBoard.refresh(world.getWordSet(), world.getUnicorn());
        //animTimer.start();
        System.out.println("fa render");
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
