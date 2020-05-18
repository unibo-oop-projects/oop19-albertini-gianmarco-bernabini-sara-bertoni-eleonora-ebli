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
        SceneFactory.createScene("menu");
    }
    
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void exitBtnOnClickHandler() throws IOException {
        SceneFactory.createScene("exit");
    }
}
