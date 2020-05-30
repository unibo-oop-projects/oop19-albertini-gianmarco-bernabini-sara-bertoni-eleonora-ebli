package view;

import java.util.Set;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import word.WordImpl;

/**
 * 
 * This class represent the in-game view.
 *
 */
public class GameBoard extends Pane {

    private static final String URL_IMAGE = "images/wordImage.png";
    private static final String URL_BACKGROUND = "images/gameBackground.jpg";
    private static final String FONT_NAME = "Times New Roman";
    private static final double FONT_SIZE = 30;

    private final Image cloud;
    private final Background background;

    public GameBoard(final double width, final double height) {

        this.setPrefSize(width, height);
        this.cloud = new Image(URL_IMAGE);
        this.background = createBackground();
        this.setBackground(this.background);

    }

    /**
     * Method to refresh the in game entities.
     * 
     * @param words
     *                  the entities to refresh
     * 
     */
    /* TODO va bene accettare direttamente le words? */
    public void refresh(final Set<WordImpl> words) {
        this.getChildren().clear();
        for (WordImpl w : words) {
            this.getChildren().add(wordGraphics(w.getWord(), w.getPosition().getKey(), w.getPosition().getValue()));

        }
    }

    /*
     * Method to get the chosen graphic representation for the words
     */
    private StackPane wordGraphics(final String word, final double x, final double y) {
        final StackPane panel = new StackPane();
        final Text text = new Text(word);
        final ImageView image = new ImageView(this.cloud);
        // impostazioni testo
        text.setFont(new Font(FONT_NAME, FONT_SIZE));
        text.setFill(Color.WHITESMOKE);
        text.setStroke(Color.BLACK);
        // impostazioni immagini
        image.setPreserveRatio(true); /*
                                       * Causa bug grafico (A parità di velocità parole più grandi sono rese non
                                       * visibili prima)
                                       */
        image.setFitWidth(text.getBoundsInLocal().getWidth() + 2 * FONT_SIZE);
        // impostazioni pannello
        panel.setAlignment(Pos.CENTER);
        panel.setLayoutX(x);
        panel.setLayoutY(y);
        panel.getChildren().addAll(image, text);

        return panel;
    }

    private Background createBackground() {
        return new Background(new BackgroundImage(new Image(URL_BACKGROUND), BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
                new BackgroundSize(this.getPrefWidth(), this.getPrefHeight(), false, false, false, false)));
    }

}
