package application;

import controllers.SceneFactory;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {

    private static Stage primaryStage;
//    private static Leaderboard lb = Leaderboard.getLeaderboard();
//    private static GameTimer gm;
//    private static Player p1;
//    private static Player p2;
//    private static Player p3;
//    private static Player p4;
//    private static Player p5;

    /**
     * 
     * @return the primary stage
     */
    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    /**
     * Sets the primary stage.
     * 
     * @param stage to set
     */
    public static void setPrimaryStage(final Stage stage) {
        primaryStage = stage;
    }

    @Override
    public void start(final Stage stage) throws Exception {
        setPrimaryStage(stage);
<<<<<<< HEAD
        stage.setTitle("UNItype - Typing and Spelling");
        stage.getIcons().add(new Image(Main.class.getResourceAsStream("/images/unicornIcon.png")));
        SceneFactory.createScene("menu");

//        gm = GameTimer.getGameTimer();
//        p1 = new Player("p1", gm, 10);
//        lb.addPlayer(p1);
//        p2 = new Player("p2", gm, 2);
//        lb.addPlayer(p2);
//        p3 = new Player("p3", gm, 5);
//        lb.addPlayer(p3);
//        p4 = new Player("p4", gm, 20);
//        lb.addPlayer(p4);
//        p5 = new Player("p5", gm, 100);
//        lb.addPlayer(p5);
=======
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/menu.fxml"));
        final Scene scene = new Scene(root, PreferredSceneSize.getSceneWidth(), PreferredSceneSize.getSceneHeight());
        // Stage configuration
        stage.setTitle("UNItype");
        stage.setScene(scene);
        stage.show();
>>>>>>> 06b842e22705489216289b5854341b90c20dd42f
    }

    /**
     * 
     * @param args unused
     */
    public static void main(final String[] args) {
        launch();
    }

}
