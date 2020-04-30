package common;

/**
 * 
 * Models a timer which stops at 23:59:59.
 *
 */
public class Timer implements Runnable {

    private static final int ONE_SECOND_PAUSE = 1000;
    private static final int MAX_SECONDS = 59;
    private static final int MAX_MINUTES = 59;
    private static final int MAX_HOURS = 23;
    private volatile boolean running;
    private volatile int hours;
    private volatile int minutes;
    private volatile int seconds;

    /**
     * Builds a timer.
     */
    public Timer() {
        this.hours = 0;
        this.minutes = 0;
        this.seconds = 0;
        this.running = true;
    }

    /**
     * Runs the timer.
     */
    @Override
    public void run() {
        while (running) {
            try {
                this.sleepForASecond();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
                System.out.print(this.toString());
                this.update();
        }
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

    private void incHours() {
        this.hours += 1;
    }

    private void incMinutes() {
        this.minutes += 1;
    }

    private void incSeconds() {
        this.seconds += 1;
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

    private void checkHours() {
        if (this.hoursLimitReached()) {
            this.reset();
            this.stop();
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

    private void reset() {
        this.resetHours();
        this.resetMinutes();
        this.resetSeconds();
    }

    /**
     * Updates the timer.
     */
    protected void update() {
        this.checkSeconds();
    }

    /**
     *Makes the thread sleep for a second.
     *
     * @throws InterruptedException
     *      if the thread is interrupted during the sleep
     */
    protected void sleepForASecond() throws InterruptedException {
        Thread.sleep(ONE_SECOND_PAUSE);
    }

    /**
     * Sets the status of the timer.
     * 
     * @param status
     *      thread's status
     */
    public void setRunningStatus(final boolean status) {
        this.running = status;
    }

    /**
     * 
     * @return the status
     */
    public boolean isRunning() {
        return this.running;
    }

    /**
     * Sets a flag that stops the timer.
     */
    public void stop() {
        this.setRunningStatus(false);
    }

    /**
     * Pauses the timer until it's notified.
     * 
     * @throws InterruptedException
     *      if the thread is interrupted while waiting
     */
    public void pause() throws InterruptedException {
        /*mettere un while con un flag per evitare che esca da solo dalla wait*/
        this.wait();
    }

    /**
     * Restarts the timer when it's paused.
     */
    public void restart() {
        this.notifyAll();
    }

    @Override
    public String toString() {
        return Integer.toString(hours) + " : " + Integer.toString(minutes) + " : " + Integer.toString(seconds);
    }
}
