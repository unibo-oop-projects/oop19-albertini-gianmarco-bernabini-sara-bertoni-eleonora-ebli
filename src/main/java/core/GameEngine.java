package core;

import javafx.animation.AnimationTimer;
import model.World;
import model.WorldImpl;

public class GameEngine {

    private static final double MS_PER_UPDATE = 1.0 / 60.0;
    private static final double VAL = 1000000000.0;

    private World world;
    private  AnimationTimer animTimer;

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
        while (!world.getGameState().isGameOver(world.getWordSet())) { // fin tanto che non sono in gameOver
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
                    world.update();
                    System.out.println("fa update");
                }
                if (frameTime >= 1.0) {
                    frameTime = 0;
                    fps = frames;
                    frames = 0;
                    System.out.println(fps + "fps ");
                }
            }
            if (render) {
                frames++;
                this.render();
                if (world.getGameState().isGameOver(world.getWordSet())) {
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

    }


    /**
     * 
     */
    private void render() {
        // ridisegna tutto...
        animTimer = new AnimationTimer() {

            @Override
            public void handle(final long now) {
                // settare etichetta score, timer, posizione parole(refresh)
                world.getUnicorn().getLocation();

                // String time = world.getTimer().toString();
                // String score1 = world.getScore().toString();

                // timerLbl.setText(timer.toString());
                // scoreLbl.setText(score.toString());
            }
        };
        animTimer.start();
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
