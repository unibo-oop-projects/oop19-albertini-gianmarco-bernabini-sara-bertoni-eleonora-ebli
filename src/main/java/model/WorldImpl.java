package model;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import javafx.util.Pair;
import model.components.GameTimerImpl;
import model.components.Score;
import model.components.ScoreImpl;
import model.difficulty.Difficulty;
import model.difficulty.SimpleIncreasingDifficulty;
import model.generator.StringManager;
import model.generator.StringManagerImpl;
import model.generator.WordGenerator;
import model.generator.WordGeneratorImpl;
import word.Word;

public class WorldImpl implements World {

    private static final double RANGE = 26.0;
    private static final double POS = RANGE / 2;

    private final Set<Word> wordSet = new HashSet<>();
    private Character unicorn;
    private GameState gameState;
    private Difficulty diff;
    private WordGenerator wordGenerator;
    private Score score;
    private GameTimerImpl timer;
    private SoundManager backgroundMusic = new SoundManagerImpl("src/main/resources/music/provaAudio.wav");
    private SoundManager wrongHitSound = new SoundManagerImpl("src/main/resources/music/provaAudio.wav");

    public WorldImpl() {
        final Pair<Double, Double> pos = new Pair<>(POS, 100.0);
        this.unicorn = new CharacterImpl(pos);
        this.gameState = new GameStateImpl(this.wordSet, this.unicorn);
        final StringManager stringManager = new StringManagerImpl("src/main/resources/file/parole.txt");
        this.diff = new SimpleIncreasingDifficulty(stringManager.getMaxNWord());
        this.wordGenerator = new WordGeneratorImpl(wordSet, diff, stringManager);
        score = ScoreImpl.getScore();
        timer = GameTimerImpl.getGameTimer();

    }

    /**
     * 
     * @return wordSet: the set that contain all the words of this set
     */
    @Override
    public Set<Word> getWordSet() {
        return wordSet;
    }

    /**
     * 
     * @return  true :if the wordSet is empty.
     *          false: otherwise.
     */
    @Override
    public boolean isOver() {
        return wordSet.isEmpty();
    }

    /**
     * 
     * @return the current time
     */
    @Override
    public GameTimerImpl getTimer() {
        return timer;
    }

    /**
     * 
     * @return the current score
     */
    @Override
    public Score getScore() {
        return score;
    }

    /**
     *
     * @return activeWord (optional) the unique word active in this moment.
     */
    @Override
    public Optional<Word> currentActiveWord() {
        for (var i : this.wordSet) {
            if (i.isActive()) {
                //activeWord = i;
                return Optional.of(i);
            }
        }
        return Optional.empty();
    }

    /**
     * 
     * @return music 
     */
    @Override
    public SoundManager getBackgroundMusic() {
        return this.backgroundMusic;
    }

    /**
     * 
     * @return sound
     */
    @Override
    public SoundManager getWrongHitSound() {
        return this.wrongHitSound;
    }


    /**
     * with the spawnWords method add all the words generated for this set in the
     * setWord.
     */
    public void addWords() {
        // dimensioni
        wordGenerator.spawnWords(0, RANGE, 0);
    }

    /**
     * 
     * @return gameState
     */
    @Override
    public GameState getGameState() {
        return gameState;
    }

    /**
     * 
     * @param gameState
     *
     */
    @Override
    public void setGameState(final GameState gameState) {
        this.gameState = gameState;
    }

    /**
     * 
     * @return unicorn
     */
    @Override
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
        final ScoreImpl globalScore = ScoreImpl.getScore();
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
      *this method make and update of: 
      *     unicorn's position
      *     set score and timer in a break pause
      *     increase the difficulty
      *     spawn a new set of words.
     */
    @Override
    public void update() {
        if (isOver()) { // se ho finito questo set vado in break, incremento la difficoltà, spawno il
                        // nuovo set, disabilito il personaggio.
            unicorn.changeAiming(false);
            getTimer().setWordSetPause(true);
            getScore().setWordSetPause(true);
            diff.increase();
            wordGenerator.spawnWords(0.0, RANGE, 0.0);
        } else {
            for (var i : this.wordSet) {
                i.setPosition(new Pair<>(i.getPosition().getKey(), i.getPosition().getValue() + i.getSpeed()));
            }
        }
    }

}
