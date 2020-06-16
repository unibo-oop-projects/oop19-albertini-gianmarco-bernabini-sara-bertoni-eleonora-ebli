package core;

import javafx.animation.AnimationTimer;
import javafx.scene.control.Label;
import model.World;
import model.WorldImpl;
import view.GameBoard;

public class GameEngine {

    private static final double MS_PER_UPDATE = 1.0 / 60.0;
    private static final double VAL = 1000000000.0;

    private World world;
    private AnimationTimer animTimer;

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

        boolean render = false;
        world.getGameState().startThread();
        double firstTime = 0;
        double lastTime = System.nanoTime() / VAL;
        double passTime = 0;
        double unprocessedTime = 0;

        double frameTime = 0;
        int frames = 0;
        int fps = 0;

        render(score, timer, gameBoard);
        while (!world.getGameState().isGameOver()) { // fin tanto che non sono in gameOver
            System.out.println("entra nel grande while");
            animTimer = new AnimationTimer() {

                @Override
                public void handle(final long now) {

                }
            };
            animTimer.start();
            render = false;

            firstTime = System.nanoTime() / VAL;
            passTime = firstTime - lastTime;
            lastTime = firstTime;

            unprocessedTime += passTime;
            System.out.println(unprocessedTime);
            frameTime += passTime;

            while (unprocessedTime >= MS_PER_UPDATE) {
                System.out.println("entra nel 2 while");
                unprocessedTime -= MS_PER_UPDATE;
                render = true;
                // se non ho perso e se non sono in pausa!
                if (!world.getGameState().isGameOver() && !world.getGameState().isPauseState()) {
                    world.update(score, timer, gameBoard);
                    System.out.println("fa update");
                } else {
//                    try {
//                        SceneManager.loadScene("pause2");
//                    } catch (IOException e) {
//                }
                if (frameTime >= 1.0) {
                    frameTime = 0;
                    fps = frames;
                    frames = 0;
                    System.out.println(fps + "fps ");
                }
            }
            
           if (render) {
                frames++;
                this.render(score, timer, gameBoard);
                if (world.getGameState().isGameOver()) {
                    animTimer.stop();
                }
            }
            // else {
            // try {
            // world.getGameState().getTimerThread().sleep(1);
            // } catch (InterruptedException e) {
            // e.printStackTrace();
            // }
            // }

        }
//        try {
//            SceneManager.loadScene("gameOver1");
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
       }

    }

    /**
     * 
     */
    private void render(final Label score, final Label timer, final GameBoard gameBoard) {
        // ridisegna tutto...
        world.getUnicorn().getLocation();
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
