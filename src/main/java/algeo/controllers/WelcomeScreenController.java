package algeo.controllers;

import javafx.fxml.FXML;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;

public class WelcomeScreenController {

    @FXML
    private MediaView mediaView;

    @FXML
    public void initialize() {
        // Load video dari resources
        String videoPath = getClass().getResource("/algeo/assets/Welcome Screen.mp4").toExternalForm();
        Media media = new Media(videoPath);
        MediaPlayer player = new MediaPlayer(media);

        mediaView.setMediaPlayer(player);
        player.setAutoPlay(true);

        // Saat video selesai, pindah ke Main Menu
        player.setOnEndOfMedia(() -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/algeo/fxml/MainMenu.fxml"));
                Parent root = loader.load();

                Stage stage = (Stage) mediaView.getScene().getWindow();
                Scene scene = new Scene(root, 360, 640);
                stage.setScene(scene);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
