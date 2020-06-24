package model;

import model.components.GameTimer;
import model.components.GameTimerImpl;
import model.components.Score;
import model.components.ScoreImpl;

public class RunnableTest {

    private static final int SLEEP = 10000;

    public void testScore() {
        final Score score = new ScoreImpl();
        score.setPoints(100);
        Thread scoreTh = new Thread(score);
        scoreTh.start();
        Thread th = new Thread(() -> {
            try {
                Thread.sleep(SLEEP);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            scoreTh.interrupt();
            System.out.println("SCORE: Expected: 190, Result: " + score.getGlobalScore());
        });
        th.start();
    }

    public void testGameTimer() {
        final GameTimer timer = new GameTimerImpl();
        Thread timerTh = new Thread(timer);
        timerTh.start();
        Thread th = new Thread(() -> {
            try {
                Thread.sleep(SLEEP);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            timerTh.interrupt();
            System.out.println("TIMER: Expected: 00 : 00 : 09 : 00, Result: " + timer.toString());
            System.out.println("(It's impossible to predict the perfect timing so this is a valuation)");
        });
        th.start();
    }

    public static void main(String[] args) {
        RunnableTest test = new RunnableTest();
        test.testScore();
        test.testGameTimer();
    }
}
