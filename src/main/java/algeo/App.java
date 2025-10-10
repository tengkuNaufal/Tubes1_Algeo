package algeo;

import java.io.IOException;

import algeo.modules.*;

import java.util.Scanner;
import java.util.InputMismatchException;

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
            try{
                int pilih = sc.nextInt();
                boolean isOutputFile = mainRunOutputFile(sc);
                switch (pilih) {
                    case 1 -> mainRunSPL(sc, isOutputFile);
                    case 2 -> mainRunDeterminan(sc, isOutputFile);
                    case 3 -> mainRunInvers(sc, isOutputFile);
                    case 4 -> mainRunInterpolasi(sc, isOutputFile);
                    case 5 -> mainRunRegresi(sc, isOutputFile);
                    case 6 -> {
                        running = false;
                        System.out.println("Program selesai.");
                    }
                    default -> System.out.println("Pilihan tidak valid.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Input tidak sesuai.");
                sc.nextLine();
            }
            System.out.println();
        }
    }

    // ==================== METHOD STATIC UNTUK GUI ====================

    public static void mainRunSPL(Scanner sc, boolean isOutputFile) {
        System.out.println("=== SPL ===");
        Matrix A1 = null;
        while (A1 == null) {
            System.out.println("Pilih Masukan: ");
            System.out.println("1. Input");
            System.out.println("2. Txt file");
            try{
                int pilihMasukanSpl = sc.nextInt();
                switch (pilihMasukanSpl) {
                    case 1 ->
                        {
                            try{
                                System.out.println("Pilih Jenis Matrix: ");
                                System.out.println("1. Augmented");
                                System.out.println("2. Terpisah");
                                int pilihMatrix = sc.nextInt();
                                switch (pilihMatrix){
                                    case 1 -> {
                                        A1 = Matrix.readMatrix(sc);
                                        }
                                    case 2 -> {
                                        Matrix At1 = Matrix.readMatrix(sc);
                                        Matrix At2 = Matrix.readMatrix(sc);
                                        A1 = Util.augmented(At1, At2);
                                        }
                                    default -> System.out.println("Pilihan tidak valid."); 
                                }
                            } catch (InputMismatchException e){
                                System.out.println("Input tidak sesuai.");
                                sc.nextLine();
                            }
                        }
                        
                    case 2 -> A1 = Util.readFileM(sc.next());
                    default -> System.out.println("Pilihan tidak valid.");
                }
            } catch (InputMismatchException e){
                System.out.println("Input tidak sesuai.");
                sc.nextLine();
            }
        }

        Spl solver = new Spl();
        System.out.println("Pilih metode SPL:");
        System.out.println("1. Eliminasi Gauss");
        System.out.println("2. Eliminasi Gauss-Jordan");
        System.out.println("3. Kaidah Cramer");
        System.out.println("4. Metode Invers");
        String outputFile = null;
        
        while (true){
            try{
                int metode = sc.nextInt();
                if (metode == 1) {
                    if (isOutputFile){
                    outputFile = "src/test/java/output/spl_gauss.txt";
                    Util.writeFile(outputFile, "Metode:\nEliminasi Gauss\n\nInput:\n", false);
                    Util.writeFileMatrix(outputFile, A1, true);
                    Util.writeFile(outputFile, "\nSolusi:\n", true);
                }
                    solver.gauss(A1);
                    solver.gaussJordan(A1);
                    solver.solveFromReduced(A1, outputFile);
                    break;
                } else if (metode == 2){
                    if (isOutputFile){
                    outputFile = "src/test/java/output/spl_gauss-jordan.txt";
                    Util.writeFile(outputFile, "Metode:\nEliminasi Gauss-Jordan\n\nInput:\n", false);
                    Util.writeFileMatrix(outputFile, A1, true);
                    Util.writeFile(outputFile, "\nSolusi:\n", true);
                    }
                    solver.gaussJordan(A1);
                    solver.solveFromReduced(A1, outputFile);
                    break;
                } else if (metode == 3){
                    if (isOutputFile){
                    outputFile = "src/test/java/output/spl_cramer.txt";
                    Util.writeFile(outputFile, "Metode:\nKaidah Cramer\n\nInput:\n", false);
                    Util.writeFileMatrix(outputFile, A1, true);
                    Util.writeFile(outputFile, "\nSolusi:\n", true);
                    }
                    solver.cramer(A1,outputFile);
                    break;
                } else if (metode == 4){
                    if (isOutputFile){
                    outputFile = "src/test/java/output/spl_matriks-balikan.txt";
                    Util.writeFile(outputFile, "Metode:\nMetode Matriks Balikan\n\nInput:\n", false);
                    Util.writeFileMatrix(outputFile, A1, true);
                    Util.writeFile(outputFile, "\nSolusi:\n", true);
                    }
                    solver.matrixBalikan(A1, outputFile);
                    break;
                }
                else System.out.println("Input tidak valid.");
            } catch (InputMismatchException e){
                System.out.println("Input tidak sesuai.");
                sc.nextLine();
            }
        }
    }

    public static void mainRunDeterminan(Scanner sc, boolean isOutputFile) {
        System.out.println("=== Determinan ===");
        Matrix A2 = null;
        while (A2 == null) {
            System.out.println("Pilih Masukan: ");
            System.out.println("1. Input");
            System.out.println("2. Txt file");
            try{
                int pilihMasukan = sc.nextInt();
                switch (pilihMasukan) {
                    case 1 -> A2 = Matrix.readMatrix(sc);
                    case 2 -> A2 = Util.readFileM(sc.next());
                    default -> System.out.println("Pilihan tidak valid.");
                }
            } catch (InputMismatchException e){
                System.out.println("Input tidak sesuai.");
                sc.nextLine();
            }
        }

        System.out.println("Pilih metode:");
        System.out.println("1. Reduksi Baris");
        System.out.println("2. Ekspansi Kofaktor");
        String outputFile = null;
        Double hasilDet = null;

        while (true){
            try{
                int cara = sc.nextInt();
                if (cara == 1){
                    if (isOutputFile){
                        outputFile = "src/test/java/output/determinan_reduksi.txt";
                        Util.writeFile(outputFile, "Metode:\nReduksi Baris (OBE)\n\nInput:\n", false);
                        Util.writeFileMatrix(outputFile, A2, true);
                        Util.writeFile(outputFile, "\nSolusi:\n", true);
                    }
                    hasilDet = Determinan.reduksi(A2);
                    Util.printW(outputFile, String.format("Determinan = %s\n", Util.formatADBK(hasilDet)));
                    break;
                }

                else if (cara == 2){   
                    if (isOutputFile){
                        outputFile = "src/test/java/output/determinan_ekspansi.txt";
                        Util.writeFile(outputFile, "Metode:\nEkspansi Kofaktor\n\nInput:\n", false);
                        Util.writeFileMatrix(outputFile, A2, true);                
                        Util.writeFile(outputFile, "\nSolusi:\n", true);
                    }
                    hasilDet = Determinan.ekspansi(A2);
                    Util.printW(outputFile, String.format("Determinan = %s\n", Util.formatADBK(hasilDet)));
                    break;
                }
                else System.out.println("Input tidak valid.");
            } catch (InputMismatchException e){
                System.out.println("Input tidak sesuai.");
                sc.nextLine();
            }
        }
    }

    public static void mainRunInvers(Scanner sc, boolean isOutputFile) {
        System.out.println("=== Invers Matriks ===");
        Matrix A3 = null;
        while (A3 == null) {
            System.out.println("Pilih Masukan: ");
            System.out.println("1. Input");
            System.out.println("2. Txt file");
            try{
                int pilihMasukan = sc.nextInt();
                switch (pilihMasukan) {
                    case 1 -> A3 = Matrix.readMatrix(sc);
                    case 2 -> A3 = Util.readFileM(sc.next());
                    default -> System.out.println("Pilihan tidak valid.");
                }
            } catch (InputMismatchException e){
                System.out.println("Input tidak sesuai.");
                sc.nextLine();
            }
        }

        System.out.println("Pilih metode:");
        System.out.println("1. Metode Augment");
        System.out.println("2. Metode Adjoin");
        String outputFile = null;
        Matrix hasilInvers = null;

        while (true) {
            try{
                int cara = sc.nextInt();
                if (cara == 1){
                    if (isOutputFile){
                    outputFile = "src/test/java/output/inverse_augment.txt";
                    Util.writeFile(outputFile, "Metode:\nMetode Augment\n\nInput:\n", false);
                    Util.writeFileMatrix(outputFile, A3, true);
                    Util.writeFile(outputFile, "\nSolusi:\n", true);
                    }
                    hasilInvers = Invers.augment(A3);
                    if (isOutputFile) Util.writeFileMatrix(outputFile, hasilInvers, true);
                    hasilInvers.printMatrix();
                    break;
                }
                else if (cara == 2){
                    if (isOutputFile){
                    outputFile = "src/test/java/output/inverse_adjoin.txt";
                    Util.writeFile(outputFile, "Metode:\nMetode Adjoin\n\nInput:\n", false);
                    Util.writeFileMatrix(outputFile, A3, true);
                    Util.writeFile(outputFile, "\nSolusi:\n", true);
                }
                    hasilInvers = Invers.adjoin(A3);
                    if (isOutputFile) Util.writeFileMatrix(outputFile, hasilInvers, true);
                    hasilInvers.printMatrix();
                    break;
                }
                else System.out.println("Input tidak valid.");
            } catch (InputMismatchException e){
                System.out.println("Input tidak sesuai.");
                sc.nextLine();
            }
        }
    }

    public static void mainRunInterpolasi(Scanner sc, boolean isOutputFile) {
        System.out.println("=== Interpolasi Polinomial ===");
        Matrix A4 = null;
        while (A4 == null) {
            System.out.println("Pilih Masukan: ");
            System.out.println("1. Input");
            System.out.println("2. Txt file");
            try{
                int pilihMasukan = sc.nextInt();
                switch (pilihMasukan) {
                    case 1 -> A4 = Matrix.readMatrix(sc);
                    case 2 -> A4 = Util.readFileM(sc.next());
                    default -> System.out.println("Pilihan tidak valid.");
                }
            } catch (InputMismatchException e){
                System.out.println("Input tidak sesuai.");
                sc.nextLine();
            }
            if (A4.getCol() != 2){
                A4 = null;
                System.out.println("Matrix tidak valid.");
                System.out.println("Jumlah kolom dari matrix harus berjumlah 2.");
            }
        }
        System.out.println("Pilih metode:");
        System.out.println("1. Interpolasi Polinomial");
        System.out.println("2. Interpolasi splina Bezier Kubik");
        String outputFile = null;
        double[] hasil = null;
        
        while (true) {
            try{
                int cara = sc.nextInt();
                if (cara == 1){
                    if (isOutputFile){
                    outputFile = "src/test/java/output/interpolasi_polinomial.txt";
                    Util.writeFile(outputFile, "Metode:\nInterpolasi Polinomial\n\nInput:\n", false);
                    Util.writeFileMatrix(outputFile, A4, true);
                    }
                    Util.printW(outputFile, "\nDomain:\n");
                    Util.printW(outputFile, String.format("[%s, %s]\n", Util.formatADBK(Util.minDomainInterpolasi(A4)), Util.formatADBK(Util.maxDomainInterpolasi(A4))));
                    hasil = Interpolasi.polinomial(A4);
                    Util.printW(outputFile, "\nPersamaan:\n");
                    Util.printPersPolinom(hasil, outputFile);
                    System.out.println("Input x yang ingin diuji ke persamaan (input 'q' untuk keluar)");
                    Util.functionPers(hasil);
                    break;
                }
                else if (cara == 2){
                    // Validasi jumlah titik
                    if (A4.getRow() < 4) {
                        System.out.println("Jumlah titik minimal 4 untuk spline Bezier kubik.");
                        break;
                    }
                    if (isOutputFile){
                    outputFile = "src/test/java/output/interpolasi_splina-bezier.txt";
                    Util.writeFile(outputFile, "Metode:\nInterpolasi splina Bezier Kubik\n\nInput:\n", false);
                    Util.writeFileMatrix(outputFile, A4, true);
                    }
                    Interpolasi.bezierSpline(A4, outputFile);
                    break;
                }
                else System.out.println("Input tidak valid.");
            } catch (InputMismatchException e){
                System.out.println("Input tidak sesuai.");
                sc.nextLine();
            }
        }
    }

    public static void mainRunRegresi(Scanner sc, boolean isOutputFile) {
        System.out.println("=== Regresi Linear Berganda ===");
        int n, k;
        while (true){
            try{
                System.out.println("Masukkan jumlah titik sampel: ");
                n = sc.nextInt();
                break;
            } catch (InputMismatchException e){
                System.out.println("Input tidak sesuai.");
                sc.nextLine();
            }
        }
        while (true){
            try{
                System.out.println("Masukkan jumlah peubah: ");
                k = sc.nextInt();
                break;
            } catch (InputMismatchException e){
                System.out.println("Input tidak sesuai.");
                sc.nextLine();
            }
        }
        Matrix A5 = null;
        while (A5 == null) {
            System.out.println("Pilih Masukan: ");
            System.out.println("1. Input");
            System.out.println("2. Txt file");
            try{
                int pilihMasukan = sc.nextInt();
                switch (pilihMasukan) {
                    case 1 -> A5 = Matrix.readMatrixRegresi(sc, n, k);
                    case 2 -> A5 = Util.readFileMRegression(sc.next());
                    default -> System.out.println("Pilihan tidak valid.");
                }
            } catch (InputMismatchException e){
                System.out.println("Input tidak sesuai.");
                sc.nextLine();
            }
        }

        String outputFile = null;

        if (isOutputFile){
        outputFile = "src/test/java/output/regresi_polinomial-berganda.txt";
        Util.writeFile(outputFile, "Metode:\nRegresi Polinomial Berganda\n\nInput:\n", false);
        Util.writeFileMatrixRegresi(outputFile, A5, true);
        Util.writeFile(outputFile, "\nSolusi:\n", true);
        }
        Regresi.Regression(n, k, A5, outputFile);
    }

    public static boolean mainRunOutputFile(Scanner sc){
        sc.nextLine();
        System.out.println("Apakah output ingin disimpan dalam bentuk file? (Y/N)");
        while (true){
            String answer = sc.nextLine();
            if (answer.equalsIgnoreCase("y")){
                return true;
            } 
            else if (answer.equalsIgnoreCase("n")){
                return false;
            }
            else System.out.println("Input tidak valid.");
        }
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