package view;

import java.util.Set;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import word.Word;
import model.Character;

/**
 * 
 * This class represent the in-game view.
 *
 */
public class GameBoard extends Pane {

    private static final String URL_IMAGE = "images/wordImage.png";
    private static final String URL_BACKGROUND = "images/gameBackground.jpg";
    private static final String FONT_NAME = "Times New Roman";

    private static final double FONT_PERCENTAGE = 0.025;
    private final double fontSize; // TODO
    private final double playerSize;

    private final Image cloud;

    private final Background background;

    public GameBoard(final double width, final double height) {

        this.resize(width, height);
        System.out.println(this.getWidth() + "CIAO");
        System.out.println(this.getHeight() + "CIAO");
        this.cloud = new Image(URL_IMAGE);
        this.setBorder(new Border(new BorderStroke(Color.LIGHTPINK, BorderStrokeStyle.DOTTED, null, BorderStroke.THICK))); // debug
        this.background = createBackground();
        this.setBackground(this.background);
        this.fontSize = this.getWidth() * FONT_PERCENTAGE;
        this.playerSize = this.getHeight() * 0.1;

    }

    /**
     * Method to refresh the in game entities.
     * 
     * @param words
     *                  the entities to refresh
     * 
     */
    /* TODO va bene accettare direttamente le words? */
    public void refresh(final Set<Word> words, final Character c, final double worldX, final double worldY) {
        // Se non è possibile passare nel costruttore
        final double yScale = (this.getHeight() - this.playerSize) / worldY;
        final double xScale = (this.getWidth() * 0.9) / worldX;

        this.getChildren().clear();
        for (Word w : words) {
            System.out.println(w.getSpeed());
            this.getChildren().add(wordGraphics(w.getWord(), w.getPosition().getKey() * xScale,
                    w.getPosition().getValue() * yScale, w.isActive()));

        }

        this.getChildren().add(playerGraphics(c.getLocation().getKey() * xScale, c.getLocation().getValue() * yScale));
    }

    // public void refresh1(final Set<Pair<String, Pair<Integer, Integer>>>
    // nonActiveWords,
    // final Optional<Pair<String, Pair<Integer, Integer>>> active, final
    // Pair<Integer, Integer> c) {
    // this.getChildren().clear();
    // for (Pair<String, Pair<Integer, Integer>> w : nonActiveWords) {
    // this.getChildren().add(wordGraphics(w.getKey(), w.getValue().getKey(),
    // w.getValue().getKey(), false));
    // }
    // if (active.isPresent()) {
    // final Pair<String, Pair<Integer, Integer>> activeWord = active.get();
    // this.getChildren()
    // .add(wordGraphics(activeWord.getKey(), activeWord.getValue().getKey(),
    // activeWord.getValue().getKey(), true));
    // }
    // this.getChildren().add(playerGraphics(c.getKey(), c.getValue()));
    // }

    /*
     * Method to get the chosen graphic representation for the words
     */
    private StackPane wordGraphics(final String word, final double x, final double y, final boolean selected) {

        final StackPane panel = new StackPane();
        final Text text = new Text(word);
        final ImageView image = new ImageView(this.cloud);
        // impostazioni testo
        text.setFont(new Font(FONT_NAME, fontSize));
        text.setFill(selected ? Color.AQUAMARINE : Color.WHITESMOKE);
        text.setStroke(Color.BLACK);
        // impostazioni immagini
        image.setPreserveRatio(true);
        /*
         * Causa bug grafico (A parità di velocità parole più grandi sono rese non
         * visibili prima)
         */
        image.setFitWidth(text.getBoundsInLocal().getWidth() + 2 * fontSize);
        // impostazioni pannello
        panel.setAlignment(Pos.CENTER);
        panel.setLayoutX(x);
        panel.setLayoutY(y);
        panel.getChildren().addAll(image, text);

        return panel;
    }

    private Circle playerGraphics(final double x, final double y) {
        Circle circle = new Circle();
        circle.setRadius(playerSize / 2);
        circle.setCenterX(x);
        circle.setCenterY(y + playerSize/2);
        System.out.println(circle);

        return circle;

    }

    private Background createBackground() {
        // NO PERCHE' NON RESIZA CORRETTAMENTE
        // return new Background(new BackgroundImage(new Image(URL_BACKGROUND),
        // BackgroundRepeat.NO_REPEAT,
        // BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
        // new BackgroundSize(BackgroundSize.AUTO,BackgroundSize.AUTO, false,
        // false,false , false)));

        BackgroundFill backgroundFill = new BackgroundFill(new ImagePattern(new Image(URL_BACKGROUND)), CornerRadii.EMPTY,
                Insets.EMPTY);
        return new Background(backgroundFill);
    }

}
