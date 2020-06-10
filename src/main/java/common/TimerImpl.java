package common;

import com.google.gson.annotations.Expose;

/**
 * 
 * Models a timer which stops at 23:59:59:09.
 *
 */
public abstract class TimerImpl implements Timer, Runnable {

    private static final int ONE_TENTH_PAUSE = 100;
    private static final int MAX_HOURS = 23;
    private static final int MAX_MINUTES = 59;
    private static final int MAX_SECONDS = 59;
    private static final int MAX_TENTHS = 9;
    private static final String STANDARD_FORMAT = "%02d";
//    private volatile boolean running;
//    private volatile boolean pause;
    @Expose
    private int hours;
    @Expose
    private int minutes;
    @Expose
    private int seconds;
    @Expose
    private int tenths;

    /**
     * Builds a timer.
     */
    public TimerImpl() {
        this.hours = 0;
        this.minutes = 0;
        this.seconds = 0;
        this.tenths = 0;
//        this.running = true;
    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    public int getSeconds() {
        return seconds;
    }

    public int getTenths() {
        return tenths;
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

    private void incHours() {
        this.hours += 1;
    }

    private void incMinutes() {
        this.minutes += 1;
    }

    private void incSeconds() {
        this.seconds += 1;
    }

    private void incTenths() {
        this.tenths += 1;
    }

    private boolean hoursLimitReached() {
        return this.hours == MAX_HOURS;
    }

    private boolean minutesLimitReached() {
        return this.minutes == MAX_MINUTES;
    }

    private boolean secondsLimitReached() {
        return this.seconds == MAX_SECONDS;
    }

    private boolean tenthsLimitReached() {
        return this.tenths == MAX_TENTHS;
    }

    private void checkHours() {
        if (this.hoursLimitReached()) {
            this.reset();
//            this.stop();
        } else {
            this.incHours();
        }
    }

    private void checkMinutes() {
        if (this.minutesLimitReached()) {
            this.resetMinutes();
            this.checkHours();
        } else {
            this.incMinutes();
        }
    }

    private void checkSeconds() {
        if (this.secondsLimitReached()) {
            this.resetSeconds();
            this.checkMinutes();
        } else {
            this.incSeconds();
        }
    }

    private void checkTenths() {
        if (this.tenthsLimitReached()) {
            this.resetTenths();
            this.checkSeconds();
        } else {
            this.incTenths();
        }
    }

    private int compareSec(final Timer t) {
        return (this.seconds != t.getSeconds()) ? this.seconds - t.getSeconds() : this.tenths - t.getTenths();
    }

    private int compareMin(final Timer t) {
        return (this.minutes != t.getMinutes()) ? this.minutes - t.getMinutes() : this.compareSec(t);
    }

    /**
     * Updates the timer.
     */
    protected void increment() {
        this.checkTenths();
    }

    /**
     *Makes the thread sleep for a second.
     *
     * @throws InterruptedException
     *      if the thread is interrupted during the sleep
     */
    protected void sleepForATenth() throws InterruptedException {
        Thread.sleep(ONE_TENTH_PAUSE);
    }

//    /**
//     * Returns the current status of the timer.
//     * 
//     * @return the status
//     */
//    public boolean isRunning() {
//        return this.running;
//    }
//
//    /**
//     * Returns whether the timer is paused or not.
//     * @return the status of the pause
//     */
//    public boolean isPaused() {
//        return pause;
//    }

//    /**
//     * Sets the flag that stops the timer.
//     */
//    public void stop() {
////        this.running = false;
//    } 
//
//    /**
//     * Pauses the timer until it's notified.
//     */
//    public void pause() {
////        this.pause = true;
//    }
//
//    /**
//     * Restarts the timer when it's paused.
//     */
//    public void restart() {
////        this.pause = false;
//    }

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
     * Runs the timer.
     */
    @Override
    public abstract void run();

    @Override
    public final int compareTo(final Timer t) {
        return (this.hours != t.getHours()) ? this.hours - t.getHours() : this.compareMin(t);
    }

    /**
     * Converts the timer to a string.
     */
    @Override
    public String toString() {
        return String.format(STANDARD_FORMAT, this.hours) + " : " + String.format(STANDARD_FORMAT, this.minutes)
                + " : " + String.format(STANDARD_FORMAT, this.seconds) + " : " + String.format(STANDARD_FORMAT, this.tenths);
    }
}
