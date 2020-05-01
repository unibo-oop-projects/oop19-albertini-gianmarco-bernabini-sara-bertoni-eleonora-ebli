package controllers;

import java.io.IOException;

import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import view.PreferredSceneSize;

/**
 * The Controller related to the menu.fxml GUI.
 *
 */
public final class GUIMenuController {

    @FXML
    private Label titleLbl;

    @FXML
    private Button startBtn;

    @FXML
    private Button leaderboardBtn;

    @FXML
    private Button tutorialBtn;

    @FXML
    private Button settingsBtn;

    @FXML
    public void startBtnOnClickHandler() throws IOException {
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/game.fxml"));
        final Scene gameScene = new Scene(root, PreferredSceneSize.getSceneWidth(), PreferredSceneSize.getSceneHeight());
        Main.getPrimaryStage().setTitle("Game");
        Main.getPrimaryStage().setScene(gameScene);
        Main.getPrimaryStage().show();
    }

    @FXML
    public void leaderboardBtnOnClickHandler() throws IOException {
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/leaderboard.fxml"));
        final Scene leaderboardScene = new Scene(root, PreferredSceneSize.getSceneWidth(), PreferredSceneSize.getSceneHeight());
        Main.getPrimaryStage().setTitle("Leaderboard");
        Main.getPrimaryStage().setScene(leaderboardScene);
        Main.getPrimaryStage().show();
    }

    @FXML
    public void tutorialBtnOnClickHandler() {
        System.out.print("tutorial");
    }

    @FXML
    public void settingsBtnOnClickHandler() {
        System.out.print("settings");
    }
}
