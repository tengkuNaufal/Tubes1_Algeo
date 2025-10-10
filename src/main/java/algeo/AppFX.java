package algeo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.scene.Parent;

public class AppFX extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/algeo/fxml/WelcomeScreen.fxml"));
        Scene scene = new Scene(root, 360, 640);
        stage.setScene(scene);
        stage.setTitle("thematrix");
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/algeo/assets/LogoGUI.png")));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
