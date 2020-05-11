package controllers;

import java.io.IOException;

import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import view.PreferredSceneSize;

public class GUIGameOver1Controller {
    
    @FXML
    private ImageView image;
    
    @FXML
    private Label gameOverLbl;
    
    @FXML
    private VBox vrtBox;
    
    @FXML
    private Button reStartBtn;
    
    @FXML 
    private Button menuBtn;
    
    @FXML
    private Button exitBtn;
    
    @FXML 
    private Label placeLbl;
    
    @FXML
    private Label timerLbl;
    
    @FXML
    private Label scoreLbl;
    
    @FXML
    private Text nameLbl;
    
    @FXML
    private TextField textText;
    
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void reStartBtnOnClickHandler() throws IOException {
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/game.fxml"));
        final Scene gameScene = new Scene(root, PreferredSceneSize.getSceneWidth(), PreferredSceneSize.getSceneHeight());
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
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/menu.fxml"));
        final Scene gameScene = new Scene(root, PreferredSceneSize.getSceneWidth(), PreferredSceneSize.getSceneHeight());
        Main.getPrimaryStage().setTitle("Menu");
        Main.getPrimaryStage().setScene(gameScene);
        Main.getPrimaryStage().show();
    }
    
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void exitBtnOnClickHandler() throws IOException {
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/exit.fxml"));
        final Scene gameScene = new Scene(root, PreferredSceneSize.getSceneWidth(), PreferredSceneSize.getSceneHeight());
        Main.getPrimaryStage().setTitle("Exit");
        Main.getPrimaryStage().setScene(gameScene);
        Main.getPrimaryStage().show();
    }
    

}
