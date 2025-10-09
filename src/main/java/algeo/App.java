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
            try {
                int pilih = sc.nextInt();
                switch (pilih) {
                    case 1:
                        System.out.println("=== SPL ===");
                        Matrix A1 = null;
                        while (A1 == null) {
                            System.out.println("Pilih Masukan: ");
                            System.out.println("1. Input");
                            System.out.println("2. Txt file");
                            try {
                                int pilihMasukanSpl = sc.nextInt();
                                switch (pilihMasukanSpl) {
                                    case 1:
                                        A1 = Matrix.readMatrix(sc);
                                        break;

                                    case 2:
                                        A1 = Util.readFileM(sc.next());
                                        break;

                                    default:
                                        System.out.println("Pilihan tidak valid.");
                                        break;
                                }
                            } catch (Exception e){
                                System.out.println("Masukan harus berupa angka!");
                                sc.nextLine();
                            }

                        }
                        Spl solver = new Spl();
                        System.out.println("Pilih metode SPL:");
                        System.out.println("1. Eliminasi Gauss");
                        System.out.println("2. Eliminasi Gauss-Jordan");
                        System.out.println("3. Kaidah Cramer");
                        System.out.println("4. Metode Invers");
                        try {
                            int metode = sc.nextInt();
                            switch (metode) {
                                case 1:
                                    solver.gauss(A1);
                                    solver.gaussJordan(A1);
                                    solver.solveFromReduced(A1);
                                    break;

                                case 2:
                                    solver.gaussJordan(A1);
                                    solver.solveFromReduced(A1);
                                    break;

                                case 3:
                                    solver.cramer(A1);
                                    break;

                                case 4:
                                    solver.matrixBalikan(A1);
                                    break;

                                default:
                                    System.out.println("Pilihan tidak valid.");
                                    break;
                            }
                        } catch (Exception e){
                            System.out.println("Pilihan tidak valid.");
                            sc.nextLine();
                        }
                        break;

                    case 2:
                        System.out.println("=== Determinan ===");
                        Matrix A2 = null;
                        while (A2 == null) {
                            System.out.println("Pilih Masukan: ");
                            System.out.println("1. Input");
                            System.out.println("2. Txt file");
                            int pilihMasukanSpl = sc.nextInt();
                            switch (pilihMasukanSpl) {
                                case 1:
                                    A2 = Matrix.readMatrix(sc);
                                    break;

                                case 2:
                                    A2 = Util.readFileM(sc.next());
                                    break;

                                default:
                                    System.out.println("Pilihan tidak valid.");
                                    break;
                            }
                        }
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
                        System.out.println("Determinan = " + hasilDet);
                        break;

                    case 3:
                        System.out.println("=== Invers Matriks ===");
                        Matrix A3 = null;
                        while (A3 == null) {
                            System.out.println("Pilih Masukan: ");
                            System.out.println("1. Input");
                            System.out.println("2. Txt file");
                            int pilihMasukanSpl = sc.nextInt();
                            switch (pilihMasukanSpl) {
                                case 1:
                                    A3 = Matrix.readMatrix(sc);
                                    break;

                                case 2:
                                    A3 = Util.readFileM(sc.next());
                                    break;

                                default:
                                    System.out.println("Pilihan tidak valid.");
                                    break;
                            }
                        }
                        Invers inv = new Invers();
                        System.out.println("Pilih metode:");
                        System.out.println("1. Augment");
                        System.out.println("2. Adjoint");
                        int pilihMasukanInv = sc.nextInt();
                        switch (pilihMasukanInv) {
                            case 1:
                                Matrix hasilInv1 = inv.augment(A3);
                                System.out.println("Matriks Invers:");
                                hasilInv1.printMatrix();
                                break;
                            case 2:
                                Matrix hasilInv2 = inv.adjoin(A3);
                                System.out.println("Matriks Invers:");
                                hasilInv2.printMatrix();
                                break;
                        }
                        break;

                    case 4:
                        System.out.println("=== Interpolasi Polinomial ===");
                        Matrix A4 = null;
                        while (A4 == null) {
                            System.out.println("Pilih Masukan: ");
                            System.out.println("1. Input");
                            System.out.println("2. Txt file");
                            int pilihMasukanSpl = sc.nextInt();
                            switch (pilihMasukanSpl) {
                                case 1:
                                    A4 = Matrix.readMatrix(sc);
                                    break;

                                case 2:
                                    A4 = Util.readFileM(sc.next());
                                    break;

                                default:
                                    System.out.println("Pilihan tidak valid.");
                                    break;
                            }
                        }
                        Interpolasi interp = new Interpolasi();
                        interp.polinomial(A4);
                        break;

                    case 5:
                        System.out.println("=== Regresi Linear Berganda ===");
                        Regresi regresi = new Regresi();
                        System.out.println("Jumlah titik sampel: ");
                        int n = sc.nextInt();
                        System.out.println("Jumlah peubah: ");
                        int k = sc.nextInt();
                        Matrix A5 = null;
                        while (A5 == null) {
                            System.out.println("Pilih Masukan: ");
                            System.out.println("1. Input");
                            System.out.println("2. Txt file");
                            int pilihMasukanSpl = sc.nextInt();
                            switch (pilihMasukanSpl) {
                                case 1:
                                    A5 = Matrix.readMatrixRegresi(sc, n, k);
                                    break;

                                case 2:
                                    A5 = Util.readFileMRegression(sc.next());
                                    break;

                                default:
                                    System.out.println("Pilihan tidak valid.");
                                    break;
                            }
                        }
                        regresi.Regression(n, k, A5);
                        break;

                    case 6:
                        running = false;
                        System.out.println("Program selesai.");
                        break;

                    default:
                        System.out.println("Pilihan tidak valid.");
                }
            } catch (Exception e){
                System.out.println("Masukan tidak valid!");
                sc.nextLine();
            }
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