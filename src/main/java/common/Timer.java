package common;

public interface Timer extends Comparable<Timer>  {

    int getHours();
    int getMinutes();
    int getSeconds();
    int getTenths();
    /**
     * Resets the timer.
     */
    void reset();
}
