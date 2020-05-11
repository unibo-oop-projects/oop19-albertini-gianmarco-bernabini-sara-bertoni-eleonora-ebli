package controllers;

import java.io.IOException;

import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import view.PreferredSceneSize;

public class GUIPause1Controller {

    @FXML
    private VBox vertBox;
    
    @FXML
    private Button continueBtn;
    
    @FXML
    private Button tutorialBtn;
    
    @FXML
    private Button menuBtn;
    
    @FXML
    private Button exitBtn;
    
    @FXML
    private ImageView sadUni;
    
    @FXML
    private Label pauseLbl;
    
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void continueBtnOnClickHandler() throws IOException {
        System.out.println("il gioco riprende");
    }
    
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void tutorialBtnOnClickHandler() throws IOException {
        System.out.println("tutorial testuale");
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
