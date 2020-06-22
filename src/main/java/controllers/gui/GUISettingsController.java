package controllers.gui;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import application.Main;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import model.SoundManager;
import view.SceneManager;
import view.SceneManager.Scenes;

/**
 * The Controller related to the settings.fxml GUI.
 *
 */
public class GUISettingsController implements Initializable {
    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double FULL_SCREEN = 1.0;
    private static final double BIG = 0.90;
    private static final double MEDIUM = 0.75;
    private static final double SMALL = 0.60;
    private static final String FULL_SCREEN_CHOICE = "FULL SCREEN";
    private static final String DIM90_CHOICE = "90%";
    private static final String DIM75_CHOICE = "75%";
    private static final String DIM60_CHOICE = "60%";

    private final ObservableList<String> screenSizeList = FXCollections.observableArrayList(FULL_SCREEN_CHOICE, DIM90_CHOICE, DIM75_CHOICE, DIM60_CHOICE);
    private boolean soundSettings = true;

    @FXML
    private ImageView img;

    @FXML
    private Button exitBtn;

    @FXML
    private ComboBox<String> screenSizeBox;

    @FXML
    private CheckBox musicBox;

    @FXML
    private CheckBox soundBox;

    @Override
    public final void initialize(final URL location, final ResourceBundle resources) {
        SceneManager.setSceneBackground(img);

        screenSizeBox.setValue(DIM90_CHOICE);
        screenSizeBox.setItems(screenSizeList);
    }

    /**
     * 
     * @return secreenSizeBox.value
     *      Screen size set at the moment in double
     */
    public final Double getScreenSizeDimensions() {
        switch (screenSizeBox.getValue()) {
        case FULL_SCREEN_CHOICE: 
            return FULL_SCREEN;
        case DIM90_CHOICE:
            return BIG;
        case DIM75_CHOICE:
            return MEDIUM;
        case DIM60_CHOICE:
            return SMALL;
        default:
            System.out.println("Error, screenSizeSettings not detected.");
            return 0.0;
        }
    }

    /**
     * 
     * @return soundSettings
     *      Current settings for sounds
     */
    public final boolean isSoundSettings() {
        return this.soundSettings;
    }

    @FXML
    public final void setMusicSettings() {
        if (this.musicBox.isSelected()) {
            this.getSoundManager().loop();
        } else {
            this.getSoundManager().stop();
        }
    }

    @FXML
    public final void setSoundSettings() {
        this.soundSettings = this.soundBox.isSelected();
    }

    @FXML
    public final void screenSizeSelection() {
        String screenSizeChoice;
        final Stage stage = Main.getPrimaryStage();
        screenSizeChoice = screenSizeBox.getSelectionModel().getSelectedItem();
        switch (screenSizeChoice) {
            case FULL_SCREEN_CHOICE: 
                stage.setFullScreen(true);
                break;
            case DIM90_CHOICE:
                stage.setFullScreen(false);
                stage.setWidth(SCREEN_SIZE.getWidth() * BIG);
                stage.setHeight(SCREEN_SIZE.getHeight() * BIG);
                break;
            case DIM75_CHOICE:
                stage.setFullScreen(false);
                stage.setWidth(SCREEN_SIZE.getWidth() * MEDIUM);
                stage.setHeight(SCREEN_SIZE.getHeight() * MEDIUM);
                break;
            case DIM60_CHOICE:
                stage.setFullScreen(false);
                stage.setWidth(SCREEN_SIZE.getWidth() * SMALL);
                stage.setHeight(SCREEN_SIZE.getHeight() * SMALL);
                break;
            default:
                System.out.println("Error, screenSizeSettings not detected.");
                break;
        }
    }

    @FXML
    public final void exitBtnOnClickHandler() throws IOException {
        this.soundSettings = this.soundBox.isSelected();
        SceneManager.showScene(Scenes.MENU);
    }

    private SoundManager getSoundManager() {
        final GUIGameController gameController = Scenes.GAME.getController();

        return gameController.getEngine().getWorld().getBackgroundMusic();
    }
}
