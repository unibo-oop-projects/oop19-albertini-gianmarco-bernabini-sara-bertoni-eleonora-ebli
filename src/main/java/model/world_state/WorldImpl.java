package model.world_state;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import javafx.util.Pair;
import model.Character;
import model.CharacterImpl;
import model.SoundManager;
import model.SoundManagerImpl;
import model.components.GameTimerImpl;
import model.components.Score;
import model.components.ScoreImpl;
import model.components.WordSetPause;
import model.difficulty.DiffValSpeedOffsetIncrement;
import model.difficulty.Difficulty;
import model.difficulty.SimpleIncreasingDifficulty;
import model.generator.StringManager;
import model.generator.StringManagerImpl;
import model.generator.WordGenerator;
import model.generator.WordGeneratorImpl;
import model.word.Word;

public class WorldImpl implements World, WordSetPause {

    private static final double RANGE = 26.0;
    private static final double POS = RANGE / 2;
    private static final int LETTERS_GAP = 4;

    private final Set<Word> wordSet = new HashSet<>();
    private final Character unicorn;
    private GameState gameState;
    private final Difficulty diff;
    private final WordGenerator wordGenerator;
    private final Score score;
    private final GameTimerImpl timer;
    private final SoundManager backgroundMusic;
    private final SoundManager wrongHitSound;
    private final SoundManager correctWordHitSound;
    private boolean wordSetPause;
    private boolean settings = true;

    public WorldImpl() {
        final Pair<Double, Double> pos = new Pair<>(POS, 100.0);
        this.unicorn = new CharacterImpl(pos);
        this.gameState = new GameStateImpl(this.wordSet, this.unicorn);
        final StringManager stringManager = new StringManagerImpl("src/main/resources/file/parole.txt", LETTERS_GAP);
        this.diff = new SimpleIncreasingDifficulty(stringManager.getMaxNWord(), new DiffValSpeedOffsetIncrement());
        this.wordGenerator = new WordGeneratorImpl(wordSet, diff, stringManager);
        score = ScoreImpl.getScore();
        timer = GameTimerImpl.getGameTimer();
        backgroundMusic = new SoundManagerImpl("src/main/resources/music/Funny-background-music-for-games.wav");
        wrongHitSound = new SoundManagerImpl("src/main/resources/music/Button-sound-wrong.wav");
        correctWordHitSound = new SoundManagerImpl("src/main/resources/music/Collect-chimes-sound-effect.wav");
    }

    /**
     * 
     * @return wordSet: a set containing all the words of this play set
     */
    @Override
    public Set<Word> getWordSet() {
        return this.wordSet;
    }

    /**
     * 
     * @return unicorn
     */
    @Override
    public Character getUnicorn() {
        return this.unicorn;
    }

    /**
     * 
     * @return the current game's state
     */
    @Override
    public GameState getGameState() {
        return this.gameState;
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
     * @return difficulty
     */
    @Override
    public Difficulty getDiff() {
        return diff;
    }

    /**
     * 
     * @return the current score
     */
    @Override
    public Score getScore() {
        return this.score;
    }

    /**
     * 
     * @return the current time
     */
    @Override
    public GameTimerImpl getTimer() {
        return this.timer;
    }

    /**
     * 
     * @return background music
     */
    @Override
    public SoundManager getBackgroundMusic() {
        return this.backgroundMusic;
    }

    /**
     * 
     * @return sound when you hit a wrong letter.
     */
    @Override
    public SoundManager getWrongHitSound() {
        return this.wrongHitSound;
    }

    /**
     * 
     * @return sound when you finish to write a full word
     */
    @Override
    public SoundManager getCorrectHitSound() {
        return this.correctWordHitSound;
    }

    /**
     * @return settings
     */
    public boolean isSettings() {
        return settings;
    }

    /**
     * @param settings
     */
    public void setSettings(final boolean settings) {
        this.settings = settings;
    }

    /**
     * with the spawnWords method, add all the words generated for this set in the
     * words set.
     */
    @Override
    public void addWords() {
        wordGenerator.spawnWords(0, RANGE, 0);
    }

    /**
     * 
     * @return true :if the wordSet is empty.
     */
    @Override
    public boolean isOver() {
        return wordSet.isEmpty();
    }

    /**
     *
     * @return activeWord (optional) the unique active word (if present) in the set.
     */
    @Override
    public Optional<Word> currentActiveWord() {
        for (var i : this.wordSet) {
            if (i.isActive()) {
                return Optional.of(i);
            }
        }
        return Optional.empty();
    }

    /**
     * When you choose to change the word to type, this method set all the param to
     * save the state of the word. Then, it change the state of the character, that
     * doesn't have a word's position reference anymore
     */
    @Override
    public void changeActive() {
        final ScoreImpl globalScore = ScoreImpl.getScore();
        final Optional<Word> activeWordTemp = currentActiveWord();
        if (activeWordTemp.isPresent()) {
            final Word activeWord = activeWordTemp.get();
            if (activeWord.getLength() > activeWord.getTyped()) {
                globalScore.resetCombo();
                activeWord.setLength(activeWord.getLength() - activeWord.getTyped());
                activeWord.setWord(activeWord.getWord().substring(activeWord.getTyped()));
                activeWord.setTyped(0);
                activeWord.setActive(false);
                globalScore.setPoints(activeWord.getTyped());
            }
        }
        unicorn.changeAiming(false);
    }

    /**
     * 
     * If you're typing the right letter of the active word this method set which is
     * the next letter to control. If you complete a full word, you increase your
     * combo and score. Else, it throw an IllegalArgumentException.
     */
    @Override
    public void damageActiveWord() {
        final ScoreImpl globalScore = ScoreImpl.getScore();
        final Word activeWord = currentActiveWord().get();
        if (activeWord.isActive()) {
            activeWord.setTyped(activeWord.getTyped() + 1);

            if (activeWord.getLength() == activeWord.getTyped()) {
                if (settings) {
                    correctWordHitSound.play();
                }
                globalScore.incCombo();
                globalScore.setPoints(activeWord.getTyped());
                wordSet.remove(activeWord);
                unicorn.changeAiming(false);
            } else {
                activeWord.setFirstLetter(activeWord.getCharAt(activeWord.getTyped()));
            }

        } else {
            throw new IllegalArgumentException();
        }
    }

    /**
     * It clear this set.
     */
    @Override
    public void resetSet() {
        wordSet.clear();
    }

    /**
     * this method make and update over: unicorn's position set score and timer in a
     * break pause increase the difficulty spawn a new set of words.
     */
    @Override
    public void update() {
        if (isOver()) {
            unicorn.changeAiming(false);
            getTimer().setWordSetPause(true);
            getScore().setWordSetPause(true);
            this.wordSetPause = true;
            diff.increase();
            wordGenerator.spawnWords(0.0, RANGE, 0.0);
        } else {
            for (var i : this.wordSet) {
                i.setPosition(new Pair<>(i.getPosition().getKey(), i.getPosition().getValue() + i.getSpeed()));
            }
        }
    }

    /**
     * Return true if you finish a set, so at the next render there must be the
     * break.
     */
    @Override
    public boolean isWordSetPause() {
        return wordSetPause;
    }

    /**
     * 
     */
    @Override
    public void setWordSetPause(final boolean wordSetPause) {
        this.wordSetPause = wordSetPause;
    }
}