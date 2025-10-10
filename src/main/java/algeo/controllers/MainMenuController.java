package algeo.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Accordion;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TitledPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MainMenuController {

    @FXML
    private ImageView logoImage;

    @FXML
    public void initialize() {
        try {
            Image logo = new Image(getClass().getResourceAsStream("/algeo/assets/logo.png"));
            logoImage.setImage(logo);
        } catch (Exception e) {
            System.out.println("Logo tidak ditemukan");
        }
        matrixInput.setPromptText("Contoh: 1 2 3");
        buildOperationAccordion();
    }

    @FXML
    private TextArea matrixInput;
    @FXML
    private GridPane previewGrid;
    @FXML
    private Label alertLabel;

    @FXML
    private void onMatrixInputChanged(KeyEvent event) {
        updatePreview(matrixInput.getText());
    }

    private void updatePreview(String input) {
        previewGrid.getChildren().clear();
        alertLabel.setText("");

        if (input.trim().isEmpty()) return;

        try {
            String[] rows = input.strip().split("\\n+");
            int maxCols = 0;
            List<List<String>> matrixData = new ArrayList<>();

            for (String row : rows) {
                String[] cols = row.trim().split("\\s+");
                matrixData.add(Arrays.asList(cols));
                maxCols = Math.max(maxCols, cols.length);
            }

            for (int i = 0; i < rows.length; i++) {
                List<String> row = matrixData.get(i);

                // tanda pembuka [
                Label open = new Label("[");
                open.setStyle("-fx-font-weight: bold;");
                previewGrid.add(open, 0, i);

                for (int j = 0; j < maxCols; j++) {
                    Label cell = new Label();
                    cell.setAlignment(Pos.CENTER);
                    cell.getStyleClass().add("matrix-cell");

                    if (j < row.size()) {
                        cell.setText(row.get(j));
                    } else {
                        cell.setText("-");
                        cell.getStyleClass().add("matrix-cell-error");
                    }

                    previewGrid.add(cell, j + 1, i);
                }

                // tanda penutup ]
                Label close = new Label("]");
                close.setStyle("-fx-font-weight: bold;");
                previewGrid.add(close, maxCols + 1, i);
            }

            // Deteksi error kolom tidak konsisten
            boolean inconsistent = matrixData.stream()
                    .mapToInt(List::size)
                    .distinct()
                    .count() > 1;

            if (inconsistent) {
                alertLabel.setText("Jumlah kolom belum konsisten antar baris.");
            }

        } catch (Exception e) {
            alertLabel.setText("Format input tidak valid.");
        }
    }

    @FXML
    private Accordion operationAccordion;

    private void buildOperationAccordion() {
        operationAccordion.getPanes().clear();

        operationAccordion.getPanes().addAll(
                createSection("Sistem Persamaan Linier", "Menyelesaikan sistem persamaan dengan berbagai metode.",
                        "/algeo/assets/Spl.png",
                        "Eliminasi Gauss", "Eliminasi Gauss–Jordan", "Kaidah Cramer", "Metode Matriks Balikan"),
                createSection("Determinan", "Hitung determinan matriks dengan berbagai metode.",
                        "/algeo/assets/Determinan.png",
                        "Metode Ekspansi Kofaktor", "Metode Reduksi Baris (OBE)"),
                createSection("Invers", "Temukan matriks invers dengan berbagai metode.",
                        "/algeo/assets/Invers.png",
                        "Metode Augment", "Metode Adjoin"),
                createSection("Interpolasi", "Bentuk kurva dari titik data dengan metode polinomial dan Bézier.",
                        "/algeo/assets/Interpolasi.png",
                        "Interpolasi Polinomial", "Interpolasi splina Bézier kubik"),
                createSection("Regresi", "Temukan hubungan data dengan regresi polinomial berganda.",
                        "/algeo/assets/Regresi.png",
                        "Regresi Polinomial Berganda")
        );
    }

    private TitledPane createSection(String title, String desc, String iconPath, String... methods) {
        // Header
        ImageView icon = new ImageView(new Image(getClass().getResourceAsStream(iconPath)));
        icon.setFitWidth(28);
        icon.setFitHeight(28);
        icon.setPreserveRatio(true);

        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("header-title");

        Label descLabel = new Label(desc);
        descLabel.getStyleClass().add("header-desc");

        VBox titleBox = new VBox(2, titleLabel, descLabel);
        HBox header = new HBox(10, icon, titleBox);
        header.setAlignment(Pos.CENTER_LEFT);
        header.getStyleClass().add("custom-header");

        // Content
        VBox contentBox = new VBox(8);
        contentBox.setAlignment(Pos.CENTER_LEFT);
        contentBox.setPadding(new Insets(10));

        for (String method : methods) {
            Button btn = new Button(method);
            btn.getStyleClass().add("operation-btn");
            contentBox.getChildren().add(btn);
        }

        TitledPane pane = new TitledPane();
        pane.setGraphic(header);
        pane.setContent(contentBox);
        pane.setExpanded(false);

        return pane;
    }

    }

