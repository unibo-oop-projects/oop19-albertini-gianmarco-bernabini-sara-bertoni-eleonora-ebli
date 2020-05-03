package application;

import java.awt.Dimension;
import java.awt.Toolkit;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * This class represent the Main class of the JavaFX-based application.
 */
public final class Main extends Application {

    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double SCENE_WIDTH = SCREEN_SIZE.getWidth() * 0.9;
    private static final double SCENE_HEIGHT = SCREEN_SIZE.getHeight() * 0.9;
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
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/menu.fxml"));
        final Scene scene = new Scene(root, SCENE_WIDTH, SCENE_HEIGHT);
        // Stage configuration
        stage.setTitle("JavaFX - Complete Example");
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
