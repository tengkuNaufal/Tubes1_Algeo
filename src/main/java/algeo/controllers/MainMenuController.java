package algeo.controllers;

import algeo.modules.Matrix;
import algeo.modules.Util;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Window;

import java.io.File;
import java.util.List;

public class MainMenuController {

    @FXML private TextArea rawInputArea;
    @FXML private Spinner<Integer> rowSpinner;
    @FXML private Spinner<Integer> colSpinner;
    @FXML private Button setSizeBtn;
    @FXML private Button clearBtn;

    @FXML private GridPane previewGrid;
    @FXML private ScrollPane previewScroll;

    @FXML private Pane dragDropPane;
    @FXML private ImageView dragIcon;
    @FXML private Label dragLabel;
    @FXML private Button chooseFileBtn;
    @FXML private Button retryBtn;
    @FXML private Label uploadMsg;

    private Integer forcedRows = null;
    private Integer forcedCols = null;

    public void initialize(){
        rowSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 11, 3));
        colSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 11, 3));

        rawInputArea.textProperty().addListener((obs, oldV, newV) -> Platform.runLater(this::updatePreviewFromRawInput));

        setSizeBtn.setOnAction(e -> {
            forcedRows = rowSpinner.getValue();
            forcedCols = colSpinner.getValue();
            updatePreviewFromRawInput();
        });

        clearBtn.setOnAction(e -> {
            rawInputArea.clear();
            forcedRows = null;
            forcedCols = null;
            updatePreviewFromRawInput();
        });

        dragDropPane.setOnDragOver(this::onDragOver);
        dragDropPane.setOnDragEntered(e -> dragDropPane.getStyleClass().add("drag-hover"));
        dragDropPane.setOnDragExited(e -> dragDropPane.getStyleClass().remove("drag-hover"));
        dragDropPane.setOnDragDropped(this::onDragDropped);

        chooseFileBtn.setOnAction(e -> openFileChooser());
        retryBtn.setOnAction(e -> resetUploadState());
    }

    private void updatePreviewFromRawInput(){
        String text = rawInputArea.getText().trim();
        String[] lines = text.isEmpty() ? new String[0] : text.split("\\r?\\n");

        int rows = lines.length;
        int cols = 0;

        for (String line : lines){
            if (line.trim().isEmpty()) continue;
            String[] parts = line.trim().split("\\s+");
            if (parts.length > cols) cols = parts.length;
        }

        int useRows = forcedRows != null ? forcedRows : Math.max(rows, 0);
        int useCols = forcedCols != null ? forcedCols : Math.max(cols, 0);

        String[][] values = new String[useRows][useCols];

        for (int i = 0; i < useRows; i++){
            if (i < lines.length){
                String line = lines[i].trim();
                if (!line.isEmpty()){
                    String[] parts = line.split("\\s+");
                    for (int j = 0; j < useCols; j++){
                        if (j < parts.length) values[i][j] = parts[j];
                        else values[i][j] = null;
                    }
                } else {
                    for (int j = 0; j < useCols; j++) values[i][j] = null;
                }
            } else {
                for (int j = 0; j < useCols; j++) values[i][j] = null;
            }
        }

        renderPreviewGrid(values, useRows, useCols);
    }

  private void renderPreviewGrid(String[][] values, int rows, int cols){
    previewGrid.getChildren().clear();
    previewGrid.getRowConstraints().clear();
    previewGrid.getColumnConstraints().clear();

    for (int r = 0; r < rows; r++) {
        // Tambahkan kurung siku kiri "["
        Label leftBracket = new Label("[");
        leftBracket.getStyleClass().add("row-bracket");
        previewGrid.add(leftBracket, 0, r);

        for (int c = 0; c < cols; c++) {
            StackPane cell = new StackPane();
            cell.getStyleClass().add("cell-slot");

            Label lbl = new Label();
            String v = values[r][c];

            if (v == null || v.isEmpty()) {
                lbl.setText("-");
                cell.getStyleClass().add("cell-empty"); 
            } else {
                lbl.setText(v);
            }

            cell.getChildren().add(lbl);
            previewGrid.add(cell, c + 1, r); 
        }

        Label rightBracket = new Label("]");
        rightBracket.getStyleClass().add("row-bracket");
        previewGrid.add(rightBracket, cols + 1, r);
    }
}


    private void onDragOver(DragEvent event){
        Dragboard db = event.getDragboard();
        if (db.hasFiles()){
            List<File> files = db.getFiles();
            if (files.size() == 1 && files.get(0).getName().toLowerCase().endsWith(".txt")){
                event.acceptTransferModes(TransferMode.COPY);
            }
        }
        event.consume();
    }

    private void onDragDropped(DragEvent event){
        Dragboard db = event.getDragboard();
        boolean success = false;
        if (db.hasFiles()){
            File file = db.getFiles().get(0);
            if (file.getName().toLowerCase().endsWith(".txt")){
                Matrix m = Util.readFileM(file.getAbsolutePath());
                if (m != null){
                    onFileLoadedSuccess(m);
                    success = true;
                } else {
                    onFileLoadedFail("Format file tidak valid atau file tidak ditemukan.");
                }
            } else {
                onFileLoadedFail("Hanya file .txt yang diperbolehkan.");
            }
        }
        event.setDropCompleted(success);
        event.consume();
    }

    private void openFileChooser(){
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        Window stage = chooseFileBtn.getScene().getWindow();
        File file = chooser.showOpenDialog(stage);
        if (file != null){
            Matrix m = Util.readFileM(file.getAbsolutePath());
            if (m != null) onFileLoadedSuccess(m);
            else onFileLoadedFail("Gagal memuat file. Periksa format.");
        }
    }

    private void onFileLoadedSuccess(Matrix m){
        Platform.runLater(() -> {
            uploadMsg.setText(String.format("✔ Berhasil dimuat: %dx%d", m.getRow(), m.getCol()));
            uploadMsg.getStyleClass().removeAll("upload-error");
            if (!uploadMsg.getStyleClass().contains("upload-success")) {
                uploadMsg.getStyleClass().add("upload-success");
            }
            retryBtn.setVisible(true);
        });

        // Update preview otomatis dengan matriks dari file
        int r = m.getRow();
        int c = m.getCol();
        String[][] vals = new String[r][c];
        for (int i = 0; i < r; i++){
            for (int j = 0; j < c; j++) vals[i][j] = String.valueOf(m.getElmt(i,j));
        }
        renderPreviewGrid(vals, r, c);
        forcedRows = r; forcedCols = c;
        rowSpinner.getValueFactory().setValue(r);
        colSpinner.getValueFactory().setValue(c);
    }

    private void onFileLoadedFail(String message){
        Platform.runLater(() -> {
            uploadMsg.setText("⚠ " + message);
            uploadMsg.getStyleClass().removeAll("upload-success");
            if (!uploadMsg.getStyleClass().contains("upload-error")) {
                uploadMsg.getStyleClass().add("upload-error");
            }
            retryBtn.setVisible(true);
        });
    }


    private void resetUploadState(){
        uploadMsg.setText("");
        uploadMsg.getStyleClass().removeAll("upload-success", "upload-error");
        retryBtn.setVisible(false);
    }
}
