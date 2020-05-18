package controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import model.GameState;
import model.GameStateImpl;

public class GUIPause1Controller implements Initializable {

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
    
    @FXML
    private TextArea tutorialText;
    
    @FXML
    private Button closeBtn;
    
    private final GameState gs = new GameStateImpl();
    
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void continueBtnOnClickHandler() throws IOException {
        //richiama la gui di gioco di ele
        System.out.println("il gioco riprende");
        gs.continueState();
    }
    
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void tutorialBtnOnClickHandler() throws IOException {
        //fai il popup che si apre sopra
        tutorialText.setVisible(true);
        closeBtn.setVisible(true);
    }
    
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void menuBtnOnClickHandler() throws IOException {
        SceneFactory.createScene("menu");
        gs.gameOverState();
    }
    
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void exitBtnOnClickHandler() throws IOException {
        SceneFactory.createScene("exit");
    }
    
    /**
     * 
     */
    @FXML
    public void closeBtnOnClickHandler() throws IOException {
        tutorialText.setVisible(false);
        closeBtn.setVisible(false);
    }

    /**
     * 
     */
    @Override
    public void initialize(final URL location, final ResourceBundle resources) {
        gs.pauseState();
        tutorialText.setVisible(false);
        closeBtn.setVisible(false);
    }
    
}
