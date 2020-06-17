package model;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import javafx.scene.control.Label;
import javafx.util.Pair;
import model.difficulty.Difficulty;
import model.difficulty.SimpleIncreasingDifficulty;
import model.generator.StringManager;
import model.generator.StringManagerImpl;
import model.generator.WordGenerator;
import model.generator.WordGeneratorImpl;
import view.GameBoard;
import word.Word;

public class WorldImpl implements World {

    private final Set<Word> wordSet = new HashSet<>();
   // private Word activeWord1;
    private Character unicorn;
    private GameState gameState;
    private Difficulty diff;
    private WordGenerator wordGenerator;
    private Score score;
    private GameTimerImpl timer;

    public WorldImpl() {
        Pair<Double, Double> pos = new Pair<>(550.0, 430.0);
        this.unicorn = new CharacterImpl(pos);
        this.gameState = new GameStateImpl(this.wordSet, this.unicorn);
        StringManager stringManager = new StringManagerImpl("src/main/resources/file/parole.txt");
        this.diff = new SimpleIncreasingDifficulty(stringManager.getMaxNWord());
        this.wordGenerator = new WordGeneratorImpl(wordSet, diff, stringManager);
        score = ScoreImpl.getScore();
        timer = GameTimerImpl.getGameTimer();

    }

    /**
     * 
     * @return wordSet the set that contain all the words of this set
     */
    public Set<Word> getWordSet() {
        return wordSet;
    }

    /**
     * 
     * @return if the wordSet is empty.
     */
    public boolean isOver() {
        return wordSet.isEmpty();
    }

    /**
     * 
     * @return the current time
     */
    public GameTimerImpl getTimer() {
        return timer;
    }

    /**
     * 
     * @return th current score
     */

    public Score getScore() {
        return score;
    }

    /**
     *
     * @return activeWord the unique word active in this moment
     */
    public Optional<Word> currentActiveWord() {
        for (var i : this.wordSet) {
            if (i.isActive()) {
                //activeWord = i;
                return Optional.of(i);
            }
        }
        return Optional.empty();
    }
    // /**
    // *
    // * @return activeWord the unique word active in this moment
    // */
    // public Word currentActiveWord() {
    // for (var i : this.wordSet) {
    // if (i.isActive()) {
    // activeWord = i;
    // }
    // }
    // return activeWord;
    // }

    /**
     * with the spawnWords method add all the words generated for this set in the
     * setWord.
     */
    public void addWords() {
        // dimensioni
        wordGenerator.spawnWords(0, 1000, 0);
    }

    /**
     * 
     * @return gameState
     */
    public GameState getGameState() {
        return gameState;
    }

    /**
     * 
     * @param gameState
     *
     */
    public void setGameState(final GameState gameState) {
        this.gameState = gameState;
    }

    /**
     * 
     * @return unicorn
     */
    public Character getUnicorn() {
        return unicorn;
    }

    /**
     * when you complete a word, this method remove the word from the set if you
     * chose to change the word that you are typing, this method set all the param
     * to save the state of the word. this method also change the state of the
     * character
     */
    @Override
    public void changeActive() {
        final ScoreImpl globalScore = ScoreImpl.getScore();
        Word activeWord = currentActiveWord().get();
//        if (activeWord.getLength() == activeWord.getTyped()) {
//            globalScore.incCombo();
//            globalScore.setPoints(activeWord.getTyped());
//            wordSet.remove(activeWord);
//        }
        
 //se spazia quando non c'è non fa nulla, lavora solo se optional non è vuoto
        if (activeWord.getLength() > activeWord.getTyped()) {
            globalScore.resetCombo();
            activeWord.setLength(activeWord.getLength() - activeWord.getTyped());
            activeWord.setWord(activeWord.getWord().substring(activeWord.getTyped()));
            activeWord.setTyped(0);
            activeWord.setActive(false);
            globalScore.setPoints(activeWord.getTyped());
        }
        unicorn.changeAiming(false);
    }

    /**
     * 
     *
     * if you're typing the right letter of the active word this method set which is
     * the next letter to control. else, it throw an IllegalArgumentException
     */
    @Override
    public void damageActiveWord() {
        //System.out.println(this.currentActiveWord().get().getFirstLetter()+" AAA ");
        final ScoreImpl globalScore = ScoreImpl.getScore();
 //lavora solo se optional non è vuoto
        final Word activeWord = currentActiveWord().get();
        if (activeWord.isActive()) {
            activeWord.setTyped(activeWord.getTyped() + 1);

            if (activeWord.getLength() == activeWord.getTyped()) {
                globalScore.incCombo();
                globalScore.setPoints(activeWord.getTyped());
                wordSet.remove(activeWord);
                unicorn.changeAiming(false);
            } else {
                 activeWord.setFirstLetter(activeWord.getCharAt(activeWord.getTyped()));
            }

        } else {
            throw new IllegalArgumentException();
            // System.out.println("non sono la parola su cui stai lavorando");
        }
    }

    /**
     * it clear this set.
     */
    @Override
    public void resetSet() {
        wordSet.clear();
    }

    /**
      *
     */
    public void update() {
        if (isOver()) { // se ho finito questo set vado in break, incremento la difficoltà, spawno il
                        // nuovo set, disabilito il personaggio.
            unicorn.changeAiming(false);
            getTimer().setWordSetPause(true);
            getScore().setWordSetPause(true);
            diff.increase();
            wordGenerator.spawnWords(0.0, 1000.0, 0.0);
        } else {
            // if (!this.currentActiveWord().isEmpty()) {
            // this.unicorn.setLocation(new Pair<>(activeWord.getPosition().getKey(),
            // 455.0));
            // } else {
            // // nella poszione di defualt, nel mezzo
            // Pair<Double, Double> pos = new Pair<>(550.0, 455.0);
            // this.unicorn.setLocation(pos);
            // }
            //
            // come dire alle parole di scendere!?
            for (var i : this.wordSet) {
                i.setPosition(new Pair<>(i.getPosition().getKey(), i.getPosition().getValue() + i.getSpeed() * 7));
            }
        }
    }

}
