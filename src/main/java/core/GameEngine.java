package core;

import java.util.LinkedList;

import common.Timer;
import model.GameState;
import model.GameStateImpl;
import model.GameTimerImpl;
import model.Score;
import model.ScoreImpl;
import model.World;
import model.WorldEvent;
import model.generator.WordGenerator;
import word.Word;

//è solo di control o ne faccio uno generale?!
public class GameEngine {

    private static final long MS_PER_UPDATE = 60;
    private Score score;
    private Timer timer;
    private Character unicorn;
    private WordGenerator wordGenerator; 
    private Word setWord;
//controllo dei tasti gian!
    private LinkedList<WorldEvent> eventQueue;
    private GameState gameState;
    private World world;

    public GameEngine() {
        eventQueue = new LinkedList<WorldEvent>();
    }

    /**
     * 
     */
    public void initGame() {
        score = ScoreImpl.getScore();
        timer = GameTimerImpl.getGameTimer();
//per ele!
        //wordGenerator = new WordGenerator(null, null, null);
//setWord = da inizializzare con il set di questo turno!
//personaggio
        gameState = new GameStateImpl(world.getWordSet(), world.getUnicorn());
//controller, view 
    }

    /**
     * 
     */
    public void mainLoop() {
//DOVE GETSIRE LA PAUSA?
        long previous = System.currentTimeMillis();
        render();
        //while (!gameState.isGameOver(word)) {

          long current = System.currentTimeMillis();
          int elapsed = (int) (current - previous);
          update(elapsed);

          //waitForNextFrame(current);
          previous = current;
       // }
        renderGameOver();
    }

//    /**
//     * 
//     * @param current
//     * se dt è minore della granularita MS_PER_UPDATE del gioco devo aspettare
//     * prima di continuare il gioco.
//     * esegui l'aggiornamento del gioco solo quando il programma passa attraverso 
//     * il ciclo e il tempo trascorso dall'ultima volta in cui l'istruzione 
//     * if eseguita è almeno 1/60 di secondo.
//     */
//    protected void waitForNextFrame(final long current) {
//        long dt = System.currentTimeMillis() - current;
//        if (dt < MS_PER_UPDATE) {
//            try {
//                Thread.sleep(MS_PER_UPDATE - dt);
//            } catch (Exception e) { }
//        }
//    }

    /**
     * 
     */
    protected void processInput() {
        gameState.startThread();
    }

//    final ScoreImpl score = ScoreImpl.getScore();
//    final GameTimerImpl timer = GameTimerImpl.getGameTimer();
//    final Thread timerThread = new Thread(timer);
//    timerThread.start();
//    new Thread(() -> {
//        while (timer.isRunning()) {
//            if (!timer.isPaused()) {
//                Platform.runLater(() -> {
//                    timerLbl.setText(timer.toString());
//                    scoreLbl.setText(score.toString());
//                });
//                try {
//                    Thread.sleep(100);
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                } 
//            } 
//        }
//}).start();

    /**
     * @param elapsed
     */
    protected void update(final int elapsed) {
        //devo ritornare lo stato nell'istate elapsed di tempo, parole, punti, personaggio
    }

    /**
     * 
     */
    protected void render() {
        //ridisegna tutto...
    }

    /**
     * 
     */
    protected void renderGameOver() {
        //come sopra!
    }
}
