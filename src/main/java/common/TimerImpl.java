package common;

import com.google.gson.annotations.Expose;

/**
 * 
 * Models a timer which stops at 23:59:59:09.
 *
 */
public class TimerImpl implements Timer, Runnable {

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

    private void inc(int time) {
        time += 1;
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
        } else {
            this.inc(this.hours);
        }
    }

    private void checkMinutes() {
        if (this.minutesLimitReached()) {
            this.resetMinutes();
            this.checkHours();
        } else {
            this.inc(this.minutes);
        }
    }

    private void checkSeconds() {
        if (this.secondsLimitReached()) {
            this.resetSeconds();
            this.checkMinutes();
        } else {
            this.inc(this.seconds);
        }
    }

    private void checkTenths() {
        if (this.tenthsLimitReached()) {
            this.resetTenths();
            this.checkSeconds();
        } else {
            this.inc(this.tenths);
        }
    }

    private int compareSec(final Timer t) {
        return (this.seconds != t.getSeconds()) ? this.seconds - t.getSeconds() : this.tenths - t.getTenths();
    }

    private int compareMin(final Timer t) {
        return (this.minutes != t.getMinutes()) ? this.minutes - t.getMinutes() : this.compareSec(t);
    }

//    /**
//     *Makes the thread sleep for a second.
//     *
//     * @throws InterruptedException
//     *      if the thread is interrupted during the sleep
//     */
    private void sleepForATenth() throws InterruptedException {
        Thread.sleep(ONE_TENTH_PAUSE);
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

    public synchronized void update() {
        try {
            this.sleepForATenth();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.checkTenths();
    }

    /**
     * Runs the timer.
     */
    @Override
    public void run() {
        while (true) {
            this.update();
        }
    }

    @Override
    public final int compareTo(final Timer t) {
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
        TimerImpl other = (TimerImpl) obj;
        if (hours != other.hours) {
            return false;
        }
        if (minutes != other.minutes) {
            return false;
        }
        if (seconds != other.seconds) {
            return false;
        }
        if (tenths != other.tenths) {
            return false;
        }
        return true;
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
