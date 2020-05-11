package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.PreferredSceneSize;

/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {

    private static Stage primaryStage;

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
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/gameOver1.fxml"));
        //final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/menu.fxml"));
        final Scene scene = new Scene(root, PreferredSceneSize.getSceneWidth(), PreferredSceneSize.getSceneHeight());
        // Stage configuration
        stage.setTitle("UNItype");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * 
     * @param args unused
     */
    public static void main(final String[] args) {
        launch();
    }

}
