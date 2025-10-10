package algeo.controllers;

import algeo.modules.Matrix;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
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
import javafx.stage.Stage;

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

    @FXML
    private Accordion operationAccordion;

    private void buildOperationAccordion() {
        operationAccordion.getPanes().clear();

        operationAccordion.getPanes().addAll(
                createSection("Sistem Persamaan Linier", "Menyelesaikan sistem persamaan dengan berbagai metode.",
                        "/algeo/assets/Spl.png",
                        "Eliminasi Gauss", "Eliminasi Gauss-Jordan", "Kaidah Cramer", "Metode Matriks Balikan"),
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

            // === Event handler untuk tombol tertentu ===
            btn.setOnAction(e -> {
                switch (method) {
                    case "Eliminasi Gauss" -> openGaussSolutionPage();
                    case "Eliminasi Gauss-Jordan" -> openGaussJordanSolutionPage();
                }
            });


            contentBox.getChildren().add(btn);
        }

        TitledPane pane = new TitledPane();
        pane.setGraphic(header);
        pane.setContent(contentBox);
        pane.setExpanded(false);

        return pane;
    }

    private Matrix currentMatrix; // simpan matriks terakhir yang valid

    private void updatePreview(String input) {
        previewGrid.getChildren().clear();
        alertLabel.setText("");
        currentMatrix = null; 

        if (input.trim().isEmpty()) return;

        try {
            String[] rows = input.strip().split("\\n+");
            int rowCount = rows.length;
            int colCount = 0;
            List<List<String>> matrixData = new ArrayList<>();

            for (String row : rows) {
                String[] cols = row.trim().split("\\s+");
                matrixData.add(Arrays.asList(cols));
                colCount = Math.max(colCount, cols.length);
            }

            for (int i = 0; i < rows.length; i++) {
                List<String> row = matrixData.get(i);

                // tanda pembuka [
                Label open = new Label("[");
                open.setStyle("-fx-font-weight: bold;");
                previewGrid.add(open, 0, i);

                for (int j = 0; j < colCount; j++) {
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
                previewGrid.add(close, colCount + 1, i);
            }

            // validasi jumlah kolom
            boolean inconsistent = matrixData.stream()
                    .mapToInt(List::size)
                    .distinct()
                    .count() > 1;
            if (inconsistent) {
                alertLabel.setText("Jumlah kolom belum konsisten antar baris.");
                return;
            }

            // --- buat objek Matrix dari input ---
            Matrix m = new Matrix(rowCount, colCount);
            for (int i = 0; i < rowCount; i++) {
                for (int j = 0; j < colCount; j++) {
                    m.setElmt(Double.parseDouble(matrixData.get(i).get(j)), i, j);
                }
            }

            currentMatrix = m; 
    

        } catch (NumberFormatException e) {
            alertLabel.setText("Input hanya boleh angka dan spasi.");
        }

        updateButtonStates();
    }

    private void updateButtonStates() {
    if (currentMatrix == null) {
        setOperationButtonsDisabled(true);
        alertLabel.setText("Silakan masukkan matriks terlebih dahulu.");
        return;
    }

    int rows = currentMatrix.getRow();
    int cols = currentMatrix.getCol();

    for (TitledPane pane : operationAccordion.getPanes()) {
        VBox content = (VBox) pane.getContent();
        String sectionTitle = ((Label) ((VBox) ((HBox) pane.getGraphic()).getChildren().get(1)).getChildren().get(0)).getText();

        // Hapus pesan error lama (jika sudah ada)
        content.getChildren().removeIf(node -> node.getStyleClass().contains("section-error"));

        StringBuilder sectionErrors = new StringBuilder();

        for (var node : content.getChildren()) {
            if (node instanceof Button btn) {
                boolean enabled = switch (sectionTitle) {
                    case "Sistem Persamaan Linier" -> checkSPLCondition(btn.getText(), rows, cols);
                    case "Determinan" -> checkSquareCondition(rows, cols);
                    case "Invers" -> checkSquareCondition(rows, cols);
                    case "Interpolasi" -> checkInterpolationCondition(rows, cols);
                    case "Regresi" -> checkRegressionCondition(rows, cols);
                    default -> false;
                };
                btn.setDisable(!enabled);

                if (!enabled) {
                    String reason = getDisableReason(sectionTitle, btn.getText(), rows, cols);
                    if (!reason.isEmpty() && !sectionErrors.toString().contains(reason)) {
                        sectionErrors.append("• ").append(reason).append("\n");
                    }
                }
            }
        }

        if (sectionErrors.length() > 0) {
            Label sectionErrorLabel = new Label(sectionErrors.toString().trim());
            sectionErrorLabel.getStyleClass().add("section-error");
            sectionErrorLabel.setStyle("-fx-text-fill: #cc3300; -fx-font-size: 11px; -fx-padding: 5 0 0 10;");
            content.getChildren().add(sectionErrorLabel);
        }
    }
}

private String getDisableReason(String section, String method, int rows, int cols) {
    return switch (section) {
        case "Sistem Persamaan Linier" -> {
            if (rows < 1 || cols < 2)
                yield "Ukuran minimal untuk SPL adalah 1×2.";
            if ((method.equals("Kaidah Cramer") || method.equals("Metode Matriks Balikan")) && cols != rows + 1)
                yield "Cramer dan Matriks Balikan harus berukuran n×(n+1).";
            yield "";
        }
        case "Determinan" -> (rows != cols)
                ? "Determinan hanya dapat dihitung untuk matriks persegi."
                : "";
        case "Invers" -> (rows != cols)
                ? "Invers hanya dapat dihitung untuk matriks persegi."
                : "";
        case "Interpolasi" -> (cols != 2)
                ? "Interpolasi memerlukan matriks berukuran n×2."
                : "";
        case "Regresi" -> (cols < 2 || rows < 2)
                ? "Regresi memerlukan minimal ukuran 2×2."
                : "";
        default -> "";
    };
}


    private boolean checkSPLCondition(String method, int rows, int cols) {
        // Minimal 1x2 (ada koefisien dan hasil)
        if (rows < 1 || cols < 2) return false;

        return switch (method) {
            case "Eliminasi Gauss", "Eliminasi Gauss-Jordan" -> true;
            case "Kaidah Cramer", "Metode Matriks Balikan" -> (cols == rows + 1);
            default -> false;
        };
    }

    private boolean checkSquareCondition(int rows, int cols) {
        // Syarat matriks persegi
        return rows == cols && rows > 0;
    }

    private boolean checkInterpolationCondition(int rows, int cols) {
        // Interpolasi: n x 2
        return cols == 2 && rows >= 2;
    }

    private boolean checkRegressionCondition(int rows, int cols) {
        // Regresi: n*(k+1) — pengguna bisa atur n & k lewat input nanti,
        // tapi minimal 2x2 agar tidak kosong.
        return (rows >= 2 && cols >= 2);
    }

    private void setOperationButtonsDisabled(boolean disabled) {
        for (TitledPane pane : operationAccordion.getPanes()) {
            VBox content = (VBox) pane.getContent();
            for (var node : content.getChildren()) {
                if (node instanceof Button btn) {
                    btn.setDisable(disabled);
                }
            }
        }
    }

 private void openSolutionPage(String method) {
    try {
        if (currentMatrix == null) {
            System.err.println("Matrix belum diinisialisasi sebelum membuka halaman " + method);
            return;
        }

        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/algeo/fxml/GaussSolution.fxml")
        );
        Parent root = loader.load();

        GaussSolutionController controller = loader.getController();

        if (method.equals("Gauss")) {
            controller.showGaussSteps(currentMatrix);
        } else if (method.equals("Gauss-Jordan")) {
            controller.showGaussJordanSteps(currentMatrix);
        }

        Stage stage = (Stage) logoImage.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    private void openGaussSolutionPage() {
        openSolutionPage("Gauss");
    }

    private void openGaussJordanSolutionPage() {
        openSolutionPage("Gauss-Jordan");
    }

}

