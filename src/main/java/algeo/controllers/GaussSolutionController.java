package algeo.controllers;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextFlow;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import java.util.List;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import algeo.modules.Spl;
import algeo.modules.Matrix;

public class GaussSolutionController {

    @FXML
    private ImageView logoImage;

    @FXML
    private VBox contentBox;

    @FXML
    public void initialize() {
        // Muat logo
        try {
            Image img = new Image(getClass().getResourceAsStream("/algeo/assets/Gauss.png"));
            logoImage.setImage(img);
        } catch (Exception e) {
            System.err.println("Gagal memuat gambar: " + e.getMessage());
        }
    }

    /**
     * Menampilkan hasil eliminasi Gauss step-by-step di GUI.
     */
    public void showGaussSteps(Matrix matrix) {
        contentBox.getChildren().clear();

        // 🟩 1. Tampilkan matriks awal
        Label initTitle = new Label("Matriks Awal:");
        initTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #2c3e50;");

        VBox initMatrixBox = buildMatrixView(matrix, -1);
        VBox initBox = new VBox(6, initTitle, initMatrixBox);
        initBox.setAlignment(Pos.CENTER_LEFT);
        initBox.setStyle("-fx-background-color: #fafafa; -fx-border-color: #ddd; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10;");

        contentBox.getChildren().add(initBox);

        // 🟦 2. Proses eliminasi Gauss dengan langkah-langkah
        List<Spl.GaussStep> steps = Spl.gaussWithSteps(matrix);

        int stepIndex = 1;
        for (Spl.GaussStep step : steps) {
            VBox stepBox = new VBox(8);
            stepBox.setAlignment(Pos.CENTER_LEFT);
            stepBox.setStyle("-fx-background-color: #f9f9f9; -fx-border-color: #ddd; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10;");

            Label stepTitle = new Label("Step " + stepIndex + ": " + step.getOperationDescription());
            stepTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #2c3e50;");

            VBox matrixBox = buildMatrixView(step.getMatrix(), step.getActiveRow());

            stepBox.getChildren().addAll(stepTitle, matrixBox);
            contentBox.getChildren().add(stepBox);
            stepIndex++;
        }

        // 🟧 3. Ambil hasil akhir dari langkah terakhir
        if (!steps.isEmpty()) {
            Matrix finalMatrix = steps.get(steps.size() - 1).getMatrix();

            // Judul hasil akhir
            Label resultTitle = new Label("Hasil Akhir SPL:");
            resultTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #2c3e50;");

            // Tampilkan solusi menggunakan fungsi dari Spl.java
            String solutionText = Spl.solveFromReducedToString(finalMatrix);
            Text resultText = new Text(solutionText);
            resultText.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 13px; -fx-fill: #2e7d32;");

            TextFlow resultFlow = new TextFlow(resultText);
            resultFlow.setPrefWidth(320);
            resultFlow.setLineSpacing(4);
            resultFlow.setStyle("-fx-background-color: transparent;");

            VBox resultBox = new VBox(6, resultTitle, resultFlow);
            resultBox.setAlignment(Pos.CENTER_LEFT);
            resultBox.setStyle("-fx-background-color: #f0f9f0; -fx-border-color: #cdeccd; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10;");

            contentBox.getChildren().add(resultBox);
            VBox.setVgrow(resultBox, javafx.scene.layout.Priority.ALWAYS);
            VBox.setMargin(resultBox, new javafx.geometry.Insets(10, 0, 20, 0));

            System.out.println("=== HASIL ===");
            System.out.println(solutionText);
            System.out.println("=============");
   
        }
    }

    /**
     * Menyusun tampilan matrix sebagai grid text.
     */
    private VBox buildMatrixView(Matrix matrix, int activeRow) {
        VBox box = new VBox(4);
        for (int i = 0; i < matrix.getRow(); i++) {
            HBox rowBox = new HBox(10);
            rowBox.setAlignment(Pos.CENTER_LEFT);

            // Warnai baris aktif
            String bgColor = (i == activeRow) ? "#e8f7ff" : "transparent";
            rowBox.setStyle("-fx-background-color: " + bgColor + "; -fx-padding: 3 6 3 6;");

            for (int j = 0; j < matrix.getCol(); j++) {
                double val = matrix.getElmt(i, j);
                Label cell = new Label(String.format("%.3f", val));
                cell.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 13px; -fx-text-fill: #333;");
                rowBox.getChildren().add(cell);
            }

            if (i == activeRow) {
                Label activeTag = new Label("← Dioperasikan (R" + (i + 1) + ")");
                activeTag.setStyle("-fx-font-size: 12px; -fx-text-fill: #1976d2;");
                rowBox.getChildren().add(activeTag);
            }

            box.getChildren().add(rowBox);
        }
        return box;
    }

    public void showGaussJordanSteps(Matrix matrix) {
    contentBox.getChildren().clear();

    // 1) Matriks awal
    Label initTitle = new Label("Matriks Awal:");
    initTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #2c3e50;");
    VBox initMatrixBox = buildMatrixView(matrix, -1);
    VBox initBox = new VBox(6, initTitle, initMatrixBox);
    initBox.setAlignment(Pos.CENTER_LEFT);
    initBox.setStyle("-fx-background-color: #fafafa; -fx-border-color: #ddd; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10;");
    contentBox.getChildren().add(initBox);

    // 2) Ambil langkah-langkah Gauss-Jordan dari Spl
    List<Spl.GaussStep> steps = Spl.gaussJordanWithSteps(matrix);

    int stepIndex = 1;
    for (Spl.GaussStep step : steps) {
        VBox stepBox = new VBox(8);
        stepBox.setAlignment(Pos.CENTER_LEFT);
        stepBox.setStyle("-fx-background-color: #f9f9f9; -fx-border-color: #ddd; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10;");

        Label stepTitle = new Label("Step " + stepIndex + ": " + step.getOperationDescription());
        stepTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #2c3e50;");

        VBox matrixBox = buildMatrixView(step.getMatrix(), step.getActiveRow());

        stepBox.getChildren().addAll(stepTitle, matrixBox);
        contentBox.getChildren().add(stepBox);
        stepIndex++;
    }

    // 3) Hasil akhir (RREF) & solusi
    if (!steps.isEmpty()) {
        Matrix finalMatrix = steps.get(steps.size() - 1).getMatrix();

        Label resultTitle = new Label("Hasil Akhir SPL (RREF):");
        resultTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #2c3e50;");

        // gunakan Spl yang sudah kamu buat untuk mengembalikan string solusi
        String solutionText = Spl.solveFromReducedToString(finalMatrix);

        // TextFlow lebih andal untuk wrapping di ScrollPane
        Text resultText = new Text(solutionText);
        resultText.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 13px; -fx-fill: #2e7d32;");

        TextFlow resultFlow = new TextFlow(resultText);
        resultFlow.setPrefWidth(320);      // sesuaikan lebar card (screen 360)
        resultFlow.setLineSpacing(4);
        resultFlow.setStyle("-fx-background-color: transparent;");

        VBox resultBox = new VBox(6, resultTitle, resultFlow);
        resultBox.setAlignment(Pos.CENTER_LEFT);
        resultBox.setStyle("-fx-background-color: #f0f9f0; -fx-border-color: #cdeccd; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10;");

        // beri margin / grow agar terlihat penuh di ScrollPane
        VBox.setMargin(resultBox, new Insets(10, 0, 20, 0));
        VBox.setVgrow(resultBox, javafx.scene.layout.Priority.ALWAYS);

        contentBox.getChildren().add(resultBox);

        // debug console (boleh dihapus nanti)
        System.out.println("=== HASIL RREF ===");
        System.out.println(solutionText);
        System.out.println("==================");
    }
}

    /**
     * Untuk debug manual tanpa main app.
     */
    public void setSolutionText(String text) {
        contentBox.getChildren().clear();
        Label label = new Label(text);
        label.setWrapText(true);
        contentBox.getChildren().add(label);
    }
}
