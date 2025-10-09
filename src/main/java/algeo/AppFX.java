package algeo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class AppFX extends Application {

    @Override
    public void start(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/algeo/fxml/MainMenu.fxml"));
            Scene scene = new Scene(loader.load(), 360, 640); 
            stage.setTitle("Kalkulator Matriks");

            try {
                stage.getIcons().add(new Image(getClass().getResourceAsStream("/algeo/assets/Dragdrop.jpg")));
            } catch (Exception ignored) {}

            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Gagal memuat MainMenu.fxml.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
