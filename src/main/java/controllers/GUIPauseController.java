package controllers;

import java.io.IOException;
import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import view.PreferredSceneSize;

public class GUIPauseController {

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
    private VBox vertBox;

    /**
     * 
     * @throws IOException
     */
    @FXML
    public void continueBtnOnClickHandler() throws IOException {
        System.out.println("riprende il gioco");
    }

    /**
     * 
     * @throws IOException
     */
    @FXML
    public void tutorialBtnOnClickHandler() throws IOException {
        System.out.println("molstro il tutorial testuale");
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
        Main.getPrimaryStage().setTitle("Menu"); //sicura!?!?
        Main.getPrimaryStage().setScene(gameScene);
        Main.getPrimaryStage().show();
    }




}
