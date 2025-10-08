package algeo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.Scanner;

public class AppFX extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Algeo App - GUI (Terminal Input)");

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        Label lblTitle = new Label("=== MENU PROGRAM ALGEO ===");

        Button btnSPL = new Button("Sistem Persamaan Linear (SPL)");
        Button btnDeterminan = new Button("Determinan");
        Button btnInvers = new Button("Matriks Invers");
        Button btnInterpolasi = new Button("Interpolasi Polinomial");
        Button btnRegresi = new Button("Regresi Linear Berganda");
        Button btnKeluar = new Button("Keluar");

        root.getChildren().addAll(lblTitle, btnSPL, btnDeterminan, btnInvers, btnInterpolasi, btnRegresi, btnKeluar);

        // Scanner untuk input console
        Scanner sc = new Scanner(System.in);

        // Event handling GUI → memanggil CLI lama
        btnSPL.setOnAction(e -> {
            App.mainRunSPL(sc);  // panggil method static dari App.java
        });

        btnDeterminan.setOnAction(e -> {
            App.mainRunDeterminan(sc);
        });

        btnInvers.setOnAction(e -> {
            App.mainRunInvers(sc);
        });

        btnInterpolasi.setOnAction(e -> {
            App.mainRunInterpolasi(sc);
        });

        btnRegresi.setOnAction(e -> {
            App.mainRunRegresi(sc);
        });

        btnKeluar.setOnAction(e -> {
            sc.close();
            primaryStage.close();
        });

        Scene scene = new Scene(root, 400, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
