package controllers;

import java.io.IOException;

import application.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import view.PreferredSceneSize;
public class GUIExitController {

    @FXML
    private Text sureText;

    @FXML
    private Button noBtn;

    @FXML
    private Button yesBtn;

    @FXML
    private ImageView backgroundImage;

    /**
     * 
     * @throws IOException
     */
    @FXML
    public void noBtnOnClickHandler() throws IOException {
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layout/menu.fxml"));
        Scene gameScene = new Scene(root, PreferredSceneSize.getSceneWidth(), PreferredSceneSize.getSceneHeight());
        Main.getPrimaryStage().setTitle("Menu");
        Main.getPrimaryStage().setScene(gameScene);
        Main.getPrimaryStage().show();
    }

    //rivedi per la menata!!!
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void yesBtnOnClickHandler() throws IOException {
        //get a handle to the stage
        final Stage stage = (Stage) yesBtn.getScene().getWindow();
        //do what you have to do
        stage.close();
    }
}
