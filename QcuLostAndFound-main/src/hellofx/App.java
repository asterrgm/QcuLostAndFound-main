package hellofx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;

        // Load data once at startup so the UI can immediately show current items.
        DataStore.loadItemsFromDatabase();

        loadScene("home.fxml");
        stage.setTitle("QCU Lost and Found");
        stage.show();
    }

    public static void loadScene(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource(fxml));
            Scene scene = new Scene(loader.load());

            scene.setOnKeyTyped(e -> {
                if (!e.getCharacter().isEmpty()) {
                    AdminCodeBuffer.add(e.getCharacter().charAt(0));
                }
            });

            primaryStage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
            // Optionally: show an error dialog here instead of just printing stack trace.
        }
    }

    public static void main(String[] args) {
        launch();
    }
}