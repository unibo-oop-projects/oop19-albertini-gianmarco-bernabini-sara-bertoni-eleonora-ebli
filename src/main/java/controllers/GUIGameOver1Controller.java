package controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.regex.Pattern;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import model.GameState;
import model.GameStateImpl;
import model.GameTimer;
import model.Score;

public class GUIGameOver1Controller implements Initializable {

    /**
     * 
     */
    public static final Pattern VALID_FIRST_CHAR = Pattern.compile("\f*");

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
    private Label placeLbl;

    @FXML
    private Label timerLbl;

    @FXML
    private Label scoreLbl;

    @FXML
    private Text nameLbl;

    @FXML
    private TextField textText;
    
    private final GameState gs = new GameStateImpl();
    
    /**
     * 
     * @throws IOException
     */
    @FXML
    public void reStartBtnOnClickHandler() throws IOException {
        SceneFactory.createScene("game");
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
     * @param location
     * @param resources
     */
    @Override
    public void initialize(final URL location, final ResourceBundle resources) {
          gs.gameOverState();
          textText.setPromptText("write your name");
          textText.setOnKeyPressed(ke -> {
          KeyCode keyCode = ke.getCode();
              if (keyCode.equals(KeyCode.ENTER)) {
                  if (textText.getText() != null && !textText.getText().isEmpty()) {
//                      System.out.println("asdfghj");
//                      
//                      String nickname = textText.getText(); 
//                      if (textText.getLength() > 10 ) {
//                          
//                          nickname = nickname.substring(0, 10);
//                        }
//                     
//                      System.out.println(nickname);
                      
                      
                      String nickname = textText.getText();
                      if(/*nickname.charAt(0) != '\f'*/ !isValidFirstChar(nickname)) {
                          if(textText.getLength() > 10) {
                              nickname = nickname.substring(0, 10);
                          }
                          
                      }else {
                          textText.setText("player#");
                          nickname = textText.getText();
                          
                      }
                      System.out.println(nickname);
               } else {
                    //metto il nome di default
                   textText.setText("player#");
                   String nickname = textText.getText();
                    //salvo su leaderboard
                    System.out.println(nickname);
                }
              }
          });

        Score score = Score.getScore();
        scoreLbl.setText(score.toString());
        GameTimer timer = GameTimer.getGameTimer();
        timerLbl.setText(timer.toString());
//        Player player = new Player();
//        player.getPosition();

      }
    
    private boolean isValidFirstChar(String nickname) {
        return (VALID_FIRST_CHAR.matcher(nickname).matches());
    }


}
