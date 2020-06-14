package core;

import javafx.animation.AnimationTimer;
import model.World;
import model.WorldImpl;

public class GameEngine {

    private static final double MS_PER_UPDATE = 1.0 / 60.0;
    private static final double VAL = 1000000000.0;

    private World world;

    public GameEngine() {
        world = new WorldImpl();
    }

    /**
     * 
     * @return the current world
     */
    public World getWorld() {
        return world;
    }


//vedi se va cancellato!!!
    public void setWorld(World world) {
        this.world = world;
    }



    /**
     * 
     */
    public void mainLoop() {

        boolean render = false;
        world.getGameState().startThread();
        double firstTime = 0;
        double lastTime = System.nanoTime() / VAL;
        double passTime = 0;
        double unprocessedTime = 0;

        double frameTime = 0;
        int frames = 0;
        int fps = 0;

        render();
        while (!world.getGameState().isGameOver(world.getWordSet())) { //fin tanto che non sono in gameOver
            render = false;

            firstTime = System.nanoTime() / VAL;
            passTime = firstTime - lastTime;
            lastTime = firstTime;

            unprocessedTime += passTime;
            frameTime += passTime;

            while (unprocessedTime >= MS_PER_UPDATE) {
                unprocessedTime -= MS_PER_UPDATE;
                render = true;
                // se non ho perso e se non sono in pausa!
                if (!world.getGameState().isGameOver(world.getWordSet()) && !world.getGameState().isPauseState()) {
                    this.update();
                }

                if (frameTime >= 1.0) {
                    frameTime = 0;
                    fps = frames;
                    frames = 0;
                    System.out.println(fps);
                }
            }
            if (render) {
                frames++;
                this.render();
            } else {
               world.getGameState().waitThread();
            }

        }

    }

    /**
     * 
     */
    protected void update() {
        world.update();
    }

    /**
     * 
     */
    protected void render() {
        // ridisegna tutto...
        AnimationTimer animTimer = new AnimationTimer() {

            @Override
            public void handle(final long now) {
                // settare etichetta score, timer, posizione parole(refresh)
                world.render();
            }
        };
        animTimer.start();
        if (world.getGameState().isGameOver(world.getWordSet())) {
            animTimer.stop();
        }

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
