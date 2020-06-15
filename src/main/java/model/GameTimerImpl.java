package model;

import com.google.gson.annotations.Expose;

/**
 * 
 * Models the specific timer for this game,
 * which decreases the score of one point every second.
 *
 */
public final class GameTimerImpl implements GameTimer, Runnable {

    private static final int IN_BETWEEN_PAUSE = 3000;
    private static final int ONE_TENTH_PAUSE = 100;
    private static final int MAX_HOURS = 23;
    private static final int MAX_MINUTES = 59;
    private static final int MAX_SECONDS = 59;
    private static final int MAX_TENTHS = 9;
    private static final String STANDARD_FORMAT = "%02d";
    private volatile boolean wordSetPause;
    @Expose
    private int hours;
    @Expose
    private int minutes;
    @Expose
    private int seconds;
    @Expose
    private int tenths;
//    private volatile Score globalScore;
//    private volatile int count;

    private GameTimerImpl() {
        this.hours = 0;
        this.minutes = 0;
        this.seconds = 0;
        this.tenths = 0;
//        this.globalScore = ScoreImpl.getScore();
    }

    /**
     * Returns the instance of this class.
     * 
     * @return the instance of this class
     */
    public static GameTimerImpl getGameTimer() {
        return LazyHolderGameTimer.SINGLETON;
    }

    public int getHours() {
        return this.hours;
    }

    public int getMinutes() {
        return this.minutes;
    }

    public int getSeconds() {
        return this.seconds;
    }

    public int getTenths() {
        return this.tenths;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void reset() {
        this.resetHours();
        this.resetMinutes();
        this.resetSeconds();
        this.resetTenths();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setWordSetPause() {
        this.wordSetPause = true;
    }

    /**
     * Sleeps for a second, then decreases the score and updates the timer.
     * If the current set of words has ended, it pauses for a few seconds.
     */
    @Override
    public void run() {
        while (true) {
            this.update();
        }
    }

    @Override
    public int compareTo(final GameTimer t) {
        return (this.hours != t.getHours()) ? this.hours - t.getHours() : this.compareMin(t);
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + hours;
        result = prime * result + minutes;
        result = prime * result + seconds;
        result = prime * result + tenths;
        return result;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final GameTimerImpl other = (GameTimerImpl) obj;
        return hours == other.hours && minutes == other.minutes && seconds == other.seconds && tenths == other.tenths;
    }

    /**
     * Converts the timer to a string.
     */
    @Override
    public String toString() {
        return String.format(STANDARD_FORMAT, this.hours) + " : " + String.format(STANDARD_FORMAT, this.minutes)
                + " : " + String.format(STANDARD_FORMAT, this.seconds) + " : " + String.format(STANDARD_FORMAT, this.tenths);
    }

    private static class LazyHolderGameTimer {
        private static final GameTimerImpl SINGLETON = new GameTimerImpl();
    }

    private void resetHours() {
        this.hours = 0;
    }

    private void resetMinutes() {
        this.minutes = 0;
    }

    private void resetSeconds() {
        this.seconds = 0;
    }

    private void resetTenths() {
        this.tenths = 0;
    }

    private void checkHours() {
        if (this.hours == MAX_HOURS) {
            this.reset();
        } else {
            this.hours++;
        }
    }

    private void checkMinutes() {
        if (this.minutes == MAX_MINUTES) {
            this.resetMinutes();
            this.checkHours();
        } else {
            this.minutes++;
        }
    }

    private void checkSeconds() {
        if (this.seconds == MAX_SECONDS) {
            this.resetSeconds();
            this.checkMinutes();
        } else {
            this.seconds++;
        }
    }

    private void checkTenths() {
        if (this.tenths == MAX_TENTHS) {
            this.resetTenths();
            this.checkSeconds();
        } else {
            this.tenths++;
        }
    }

    private int compareSec(final GameTimer t) {
        return (this.seconds != t.getSeconds()) ? this.seconds - t.getSeconds() : this.tenths - t.getTenths();
    }

    private int compareMin(final GameTimer t) {
        return (this.minutes != t.getMinutes()) ? this.minutes - t.getMinutes() : this.compareSec(t);
    }

    private void sleepForX(final int time) throws InterruptedException {
        Thread.sleep(time);
    }

    private void checkWordSetPause() {
        if (this.wordSetPause) {
            try {
                this.sleepForX(IN_BETWEEN_PAUSE);
                this.wordSetPause = false;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private synchronized void update() {
        try {
            this.sleepForX(ONE_TENTH_PAUSE);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.checkTenths();
//        this.checkScore();
//        System.out.print(this.toString() + "\n");
        this.checkWordSetPause();
    }

//    private void checkScore() {
//        if (this.count == 10) {
//            globalScore.decreaseScore();
//            this.count = 0;
//        } else {
//            this.count++;
//        }
//    }
}
