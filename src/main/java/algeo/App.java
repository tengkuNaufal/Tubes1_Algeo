package algeo;
import algeo.modules.*;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("==== MENU PROGRAM ALGEO ====");
            System.out.println("1. Sistem Persamaan Linear (SPL)");
            System.out.println("2. Determinan");
            System.out.println("3. Matriks Invers");
            System.out.println("4. Interpolasi Polinomial");
            System.out.println("5. Regresi Linear Berganda");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");
            int pilih = sc.nextInt();

            switch (pilih) {
                case 1:
                    System.out.println("=== SPL ===");
                    // Contoh penggunaan kelas Spl
                    Matrix A1 = Matrix.readMatrix(sc);
                    Spl solver = new Spl();
                    System.out.println("Pilih metode SPL:");
                    System.out.println("1. Gauss");
                    System.out.println("2. Gauss-Jordan");
                    int metode = sc.nextInt();
                    if (metode == 1) {
                        solver.gauss(A1);
                    } else {
                        solver.gaussJordan(A1);
                    }
                    break;

                case 2:
                    System.out.println("=== Determinan ===");
                    Matrix A2 = Matrix.readMatrix(sc);
                    Determinan det = new Determinan();
                    System.out.println("Pilih metode:");
                    System.out.println("1. Reduksi Baris");
                    System.out.println("2. Ekspansi Kofaktor");
                    int cara = sc.nextInt();
                    double hasilDet;
                    if (cara == 1) {
                        hasilDet = det.reduksi(A2);
                    } else {
                        hasilDet = det.ekspansi(A2);
                    }
                    System.out.println("Determinannya = " + hasilDet);
                    break;

                case 3:
                    System.out.println("=== Invers Matriks ===");
                    Matrix A3 = Matrix.readMatrix(sc);
                    Invers inv = new Invers();
                    Matrix hasilInv = inv.augment(A3);
                    System.out.println("Matriks Invers:");
                    hasilInv.printMatrix();
                    break;

                case 4:
                    System.out.println("=== Interpolasi Polinomial ===");
                    Matrix A4 = Matrix.readMatrix(sc);
                    Interpolasi interp = new Interpolasi();
                    interp.polinomial(A4);
                    break;

                case 5:
                    System.out.println("=== Regresi Linear Berganda ===");
                    Regresi regresi = new Regresi();
                    int n = sc.nextInt();
                    int k = sc.nextInt();
                    regresi.Regression(n, k);
                    break;

                case 6:
                    running = false;
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
            System.out.println();
        }

        sc.close();
    }
}


// ====== MAIN GUI EXAMPLE ======
// Be sure to uncoment the section below and follow the steps written in README

/*import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

     @Override
     public void start(Stage stage) throws IOException {
         Parent root = FXMLLoader.load(getClass().getResource("/algeo/layer1.fxml"));
         root.getStylesheets().add(getClass().getResource("/algeo/application.css").toExternalForm());

         Label label = new Label("Hello JavaFX from Algeo 1!");

         stage.setScene(new Scene(root));
         stage.setTitle("Matrix Calculator");

         stage.show();
     }

     public static void main(String[] args) {
         launch(args);
     }
}*/