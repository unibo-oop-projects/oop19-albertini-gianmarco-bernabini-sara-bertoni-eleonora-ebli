package controllers;

import java.io.IOException;
import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import view.PreferredSceneSize;

public class GUIGameOverController {
    @FXML
    private  Label gameOverLbl;

    @FXML
    private Label scoreLbl;

    @FXML
    private Label placeLbl;

    @FXML
    private Label timerLbl;

    @FXML
    private Label nameLbl;

    @FXML
    private Button reStartBtn;

    @FXML
    private Button menuBtn;

    @FXML
    private Button exitBtn;

    @FXML
    private VBox vrtBox;

    /**
     * 
     * @throws IOException
     */
    @FXML
    public void reStartBtnOnClickHandler() throws IOException {
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layout/game.fxml"));
        Scene gameScene = new Scene(root, PreferredSceneSize.getSceneWidth(), PreferredSceneSize.getSceneHeight());
        Main.getPrimaryStage().setTitle("Game");
        Main.getPrimaryStage().setScene(gameScene);
        Main.getPrimaryStage().show();
    }
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void menuBtnOnClickHandler() throws IOException {
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layout/menu.fxml"));
        Scene gameScene = new Scene(root, PreferredSceneSize.getSceneWidth(), PreferredSceneSize.getSceneHeight());
        Main.getPrimaryStage().setTitle("Menu");
        Main.getPrimaryStage().setScene(gameScene);
        Main.getPrimaryStage().show();
    }
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void exitBtnOnClickHandler()throws IOException {
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layout/exit.fxml"));
        Scene gameScene = new Scene(root, PreferredSceneSize.getSceneWidth(), PreferredSceneSize.getSceneHeight());
        Main.getPrimaryStage().setTitle("Exit"); 
        Main.getPrimaryStage().setScene(gameScene);
        Main.getPrimaryStage().show();
    }
}
