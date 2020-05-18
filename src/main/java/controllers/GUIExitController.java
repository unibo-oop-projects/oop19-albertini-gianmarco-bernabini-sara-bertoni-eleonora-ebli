package controllers;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.stage.Stage;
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
        SceneFactory.createScene("menu");
    }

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
