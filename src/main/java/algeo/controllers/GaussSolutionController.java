package algeo.controllers;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;

public class GaussSolutionController {

    @FXML
    private ImageView logoImage;

    @FXML
    private VBox contentBox;

    

    @FXML
    public void initialize() {
        // Pastikan ikon Gauss dimuat dengan benar
        try {
            Image img = new Image(getClass().getResourceAsStream("/algeo/assets/Determinan.png"));
            logoImage.setImage(img);
        } catch (Exception e) {
            System.err.println("Gagal memuat gambar Gauss.jpg: " + e.getMessage());
        }

        // Placeholder awal
        Label placeholder = new Label("Hasil Eliminasi Gauss akan ditampilkan di sini.");
        placeholder.setStyle("-fx-font-size: 14px; -fx-text-fill: #333;");
        contentBox.getChildren().add(placeholder);
    }

    public void setSolutionText(String solutionText) {
        contentBox.getChildren().clear();
        Label result = new Label(solutionText);
        result.setWrapText(true);
        result.setStyle("-fx-font-size: 14px; -fx-text-fill: #222;");
        contentBox.getChildren().add(result);
    }
}
