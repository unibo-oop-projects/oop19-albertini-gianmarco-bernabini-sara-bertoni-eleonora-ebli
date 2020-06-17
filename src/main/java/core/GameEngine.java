package core;

import controllers.GUISettingsController;
import javafx.animation.AnimationTimer;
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
    private GUISettingsController guiSettings = new GUISettingsController();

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
                //System.out.println("fa update");

                try {
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                for(var i : world.getWordSet()) {
                    System.out.println(i.getWord());
                }
                

                if (world.getGameState().isGameOver()) {
                    world.getGameState().gameOverState();
                    animTimerRender.stop();
                    //guiOver.initialize(null, null);

//                    try {
//                        SceneManager.loadScene("gameOver1");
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

                if (world.getGameState().isWake()) {
                    animTimerRender.notify();
                }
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
        gameBoard.refresh(world.getWordSet(), world.getUnicorn());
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
