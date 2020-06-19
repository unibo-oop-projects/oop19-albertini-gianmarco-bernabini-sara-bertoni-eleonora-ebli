package controllers;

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

/**
 * The Controller related to the settings.fxml GUI.
 *
 */
public class GUISettingsController implements Initializable {
    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double BIG = 0.90;
    private static final double MEDIUM = 0.75;
    private static final double SMALL = 0.60;

    private final ObservableList<String> screenSizeList = FXCollections.observableArrayList("FULL SCREEN", "90%", "75%", "60%");
    private boolean musicSettings;
    private boolean soundSettings;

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

        screenSizeBox.setValue("90%");
        screenSizeBox.setItems(screenSizeList);
    }

    /**
     * 
     * @return secreenSizeBox.value
     *      Screen size set at the moment
     */
    public final String getScreenSizeDimensions() {
        return screenSizeBox.getValue();
    }

    /**
     * 
     * @return musicSettings
     *      Current settings for music
     */
    public final boolean isMusicSettings() {
        return this.musicSettings;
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
        this.musicSettings = this.musicBox.isSelected();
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
            case "FULL SCREEN": 
                stage.setFullScreen(true);
                break;
            case "90%":
                stage.setFullScreen(false);
                stage.setWidth(SCREEN_SIZE.getWidth() * BIG);
                stage.setHeight(SCREEN_SIZE.getHeight() * BIG);
                break;
            case "75%":
                stage.setFullScreen(false);
                stage.setWidth(SCREEN_SIZE.getWidth() * MEDIUM);
                stage.setHeight(SCREEN_SIZE.getHeight() * MEDIUM);
                break;
            case "60%":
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
        SceneManager.loadScene("menu");
    }
}
