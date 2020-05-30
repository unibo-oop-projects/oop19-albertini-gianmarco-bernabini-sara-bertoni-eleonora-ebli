package core;


import model.GameTimer;
import model.Score;
import model.generator.WordGenerator;

public class GameEngine {

    private Score score = Score.getScore();
    private GameTimer timer = GameTimer.getGameTimer();
    //aggiungo il personaggio
    private WordGenerator wordGenerator; //private Set<String> setWord;
    private final static double MS_PER_UPDATE= 60.0;
    
    public void run() {
        
        double previous = System.currentTimeMillis();
        double lag = 0.0;
        while (true)
        {
          double current = getCurrentTime();
          double elapsed = current - previous;
          previous = current;
          lag += elapsed;
    
          processInput();
    
          while (lag >= MS_PER_UPDATE)
          {
            update();
            lag -= MS_PER_UPDATE;
          }
    
          render();
        }
    }
    

}
