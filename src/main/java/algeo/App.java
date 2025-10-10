package algeo;

import algeo.modules.*;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mode = 0;

        // Pilihan tampilan
        while (true) {
            System.out.println("==== OPSI TAMPILAN ====");
            System.out.println("1. GUI");
            System.out.println("2. CLI (via Terminal)");
            System.out.print("Pilih tampilan (1/2): ");

            String input = sc.nextLine();
            if (input.equals("1") || input.equals("2")) {
                mode = Integer.parseInt(input);
                break;
            } else {
                System.out.println("Input tidak valid! Masukkan 1 atau 2.\n");
            }
        }

        if (mode == 1) {
            AppFX.main(args);
        } else {
            runCLI(sc);
        }

        sc.close();
    }

    // ==================== MENU CLI ====================
    private static void runCLI(Scanner sc) {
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
                case 1 -> mainRunSPL(sc);
                case 2 -> mainRunDeterminan(sc);
                case 3 -> mainRunInvers(sc);
                case 4 -> mainRunInterpolasi(sc);
                case 5 -> mainRunRegresi(sc);
                case 6 -> {
                    running = false;
                    System.out.println("Program selesai.");
                }
                default -> System.out.println("Pilihan tidak valid.");
            }
            System.out.println();
        }
    }

    // ==================== METHOD STATIC UNTUK GUI ====================

    public static void mainRunSPL(Scanner sc) {
        System.out.println("=== SPL ===");
        Matrix A1 = null;
        while (A1 == null) {
            System.out.println("Pilih Masukan: ");
            System.out.println("1. Input");
            System.out.println("2. Txt file");
            int pilihMasukanSpl = sc.nextInt();
            switch (pilihMasukanSpl) {
                case 1 -> A1 = Matrix.readMatrix(sc);
                case 2 -> A1 = Util.readFileM(sc.next());
                default -> System.out.println("Pilihan tidak valid.");
            }
        }

        Spl solver = new Spl();
        System.out.println("Pilih metode SPL:");
        System.out.println("1. Eliminasi Gauss");
        System.out.println("2. Eliminasi Gauss-Jordan");
        System.out.println("3. Kaidah Cramer");
        System.out.println("4. Metode Invers");
        int metode = sc.nextInt();

        if (metode == 1) {
            solver.gauss(A1);
            solver.gaussJordan(A1);
            solver.solveFromReduced(A1);
        } else if (metode == 2){
            solver.gaussJordan(A1);
            solver.solveFromReduced(A1);
        } else if (metode == 3){
            solver.cramer(A1);
        } else if (metode == 4){
            solver.matrixBalikan(A1);
        }
    }

    public static void mainRunDeterminan(Scanner sc) {
        System.out.println("=== Determinan ===");
        Matrix A2 = null;
        while (A2 == null) {
            System.out.println("Pilih Masukan: ");
            System.out.println("1. Input");
            System.out.println("2. Txt file");
            int pilihMasukan = sc.nextInt();
            switch (pilihMasukan) {
                case 1 -> A2 = Matrix.readMatrix(sc);
                case 2 -> A2 = Util.readFileM(sc.next());
                default -> System.out.println("Pilihan tidak valid.");
            }
        }

        Determinan det = new Determinan();
        System.out.println("Pilih metode:");
        System.out.println("1. Reduksi Baris");
        System.out.println("2. Ekspansi Kofaktor");
        int cara = sc.nextInt();
        double hasilDet = (cara == 1) ? det.reduksi(A2) : det.ekspansi(A2);
        System.out.println("Determinannya = " + hasilDet);
    }

    public static void mainRunInvers(Scanner sc) {
        System.out.println("=== Invers Matriks ===");
        Matrix A3 = null;
        while (A3 == null) {
            System.out.println("Pilih Masukan: ");
            System.out.println("1. Input");
            System.out.println("2. Txt file");
            int pilihMasukan = sc.nextInt();
            switch (pilihMasukan) {
                case 1 -> A3 = Matrix.readMatrix(sc);
                case 2 -> A3 = Util.readFileM(sc.next());
                default -> System.out.println("Pilihan tidak valid.");
            }
        }

        Invers inv = new Invers();
        Matrix hasilInv = inv.augment(A3);
        System.out.println("Matriks Invers:");
        hasilInv.printMatrix();
    }

    public static void mainRunInterpolasi(Scanner sc) {
        System.out.println("=== Interpolasi Polinomial ===");
        Matrix A4 = null;
        while (A4 == null) {
            System.out.println("Pilih Masukan: ");
            System.out.println("1. Input");
            System.out.println("2. Txt file");
            int pilihMasukan = sc.nextInt();
            switch (pilihMasukan) {
                case 1 -> A4 = Matrix.readMatrix(sc);
                case 2 -> A4 = Util.readFileM(sc.next());
                default -> System.out.println("Pilihan tidak valid.");
            }
        }

        Interpolasi interp = new Interpolasi();
        interp.polinomial(A4);
    }

    public static void mainRunRegresi(Scanner sc) {
        System.out.println("=== Regresi Linear Berganda ===");
        int n = sc.nextInt();
        int k = sc.nextInt();
        Matrix A5 = null;
        while (A5 == null) {
            System.out.println("Pilih Masukan: ");
            System.out.println("1. Input");
            System.out.println("2. Txt file");
            int pilihMasukan = sc.nextInt();
            switch (pilihMasukan) {
                case 1 -> A5 = Matrix.readMatrixRegresi(sc, n, k);
                case 2 -> A5 = Util.readFileMRegression(sc.next());
                default -> System.out.println("Pilihan tidak valid.");
            }
        }

        Regresi regresi = new Regresi();
        regresi.Regression(n, k, A5);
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