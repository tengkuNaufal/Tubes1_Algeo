package algeo.modules;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Spl {
    private static final double EPSILON = 1e-9;

    /**
    * function to check if the matrix has no solution
    *
    * @param a : matrix row echelon form
     */
    public static boolean isTidakAdaSolusi(Matrix a){
        int i,j;
        for (i = 0; i<a.getRow(); i++){
            boolean rows0 = true;
            for (j = 0; j< a.getCol(); j++) {
                if (j < a.getCol() - 1) {
                    if (a.getElmt(i, j) != 0) {
                        rows0 = false;
                        break;
                    }
                } else {
                    if (a.getElmt(i, j) != 0 && rows0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean isSolusiBanyak(Matrix a) {
        int rank = a.getRow() - Util.countZeroRows(a);
        int variabel = a.getCol() - 1;
        return variabel > rank;
    }

    /**
     * function to eliminate matrix element below the leading one
     *
     * @param a : input matrix
     * @param i : the row that contains the leading one
     */
    public static void eliminateBelow(Matrix a, int i){
        for (int j = i + 1; j < a.getRow(); j++){
            // Pengali (Multiplier)
            double pengali = a.getElmt(j, i);

            // Cek dengan toleransi
            if (Math.abs(pengali) > EPSILON) {
                if (a.getRow() <12 && a.getCol() <12) {
                    a.printMatrix();
                    System.out.println();
                }
                for (int k = 0; k < a.getCol(); k++) {
                    // Rj = Rj - pengali * Ri
                    a.setElmt(a.getElmt(j, k) - (pengali * a.getElmt(i, k)), j, k);
                }
                if (a.getRow() <12 && a.getCol() <12) {
                    System.out.println("        |");
                    System.out.println("        |");
                    System.out.printf("        |  R%d - %fR%d -> R%d\n", j + 1, pengali, i + 1, j+1);
                    System.out.println("        |");
                    System.out.println("        V");
                    a.printMatrix();
                    System.out.println();
                }
            }
        }
    }

    /**
     * function to eliminate matrix element above the leading one
     *
     * @param a : input matrix
     * @param i : the row that contains the leading one
     */
    public static void eliminateAbove(Matrix a, int i){
        for (int j = 0; j < i; j++){
            if (a.getRow() <12 && a.getCol() <12) {
                a.printMatrix();
            }
            // Pengali (Multiplier)
            double pengali = a.getElmt(j, i);

            // Cek dengan toleransi
            if (Math.abs(pengali) > EPSILON) {
                for (int k = 0; k < a.getCol(); k++) {
                    // Rj = Rj - pengali * Ri
                    a.setElmt(a.getElmt(j, k) - (pengali * a.getElmt(i, k)), j, k);
                }
                if (a.getRow() <12 && a.getCol() <12){
                    System.out.println("        |");
                    System.out.println("        |");
                    System.out.printf("        |  R%d - %fR%d -> R%d\n", j+1, pengali, i+1, j+1);
                    System.out.println("        |");
                    System.out.println("        V");
                    a.printMatrix();
                    System.out.println();
                }
            }
        }
    }

    public static void eliminateAboveNoPrint(Matrix a, int i){
        for (int j = 0; j < i; j++){
            // Pengali (Multiplier)
            double pengali = a.getElmt(j, i);

            // Cek dengan toleransi
            if (Math.abs(pengali) > EPSILON) {
                for (int k = 0; k < a.getCol(); k++) {
                    // Rj = Rj - pengali * Ri
                    a.setElmt(a.getElmt(j, k) - (pengali * a.getElmt(i, k)), j, k);
                }
            }
        }
    }

    public static double[] solveEquationUnique(Matrix a){
        int n = a.getRow();
        int m = a.getCol()-1;
        double[] solusi =  new double[m];

        for (int i = n-1; i>=0; i--){
            double sum = a.getElmt(i, m);
            for (int j = i+1; j<m; j++){
                sum -= a.getElmt(i, j) * solusi[j];
            }
            solusi[i]= sum/a.getElmt(i, i);
        }
        return solusi;
    }

    public static void gauss(Matrix A, Matrix B){
        gauss(Util.augmented(A, B));
    }

    public static void gauss(Matrix A){
        for (int i = 0; i < A.getRow() && i < A.getCol(); i++) {
            if (A.getElmt(i, i)==0) {
                for (int r = i; r<A.getRow(); r++) {
                    if (A.getElmt(r, i)!=0) {
                        Util.swapRows(A, i, r);
                        break;
                    }
                }
            }
            Util.normalisasiMatrix(A, i);
            eliminateBelow(A, i);
        }
        printPersamaan(A);
        if (!isTidakAdaSolusi(A)){
            for (int i = A.getRow() - 1; i >= 0; i--) {
                eliminateAboveNoPrint(A,i);
            }
            System.out.println(" ");
            solveFromReduced(A, null);
        }
        else{
            System.out.println("Tidak ada solusi");
        }
    }

    public static void gaussJordan(Matrix A, Matrix B){
        gaussJordan(Util.augmented(A, B));
    }

    /**
     * function to solve linear equation with gauss-Jordan method
     *
     * @param A : linear equation in an augmented matrix
     */
    public static void gaussJordan(Matrix A){
        for (int i = 0; i < A.getRow() && i < A.getCol(); i++) {
            if (A.getElmt(i, i)==0) {
                for (int r = i; r<A.getRow(); r++) {
                    if (A.getElmt(r, i)!=0) {
                        Util.swapRows(A, i, r);
                        break;
                    }
                }
            }
            Util.normalisasiMatrix(A, i);
            eliminateBelow(A, i);
        }

        if (!isTidakAdaSolusi(A)){
            for (int i = A.getRow() - 1; i >= 0; i--) {
                eliminateAbove(A,i);
            }
        }
        else{
            System.out.println("Tidak ada solusi");
        }

    }

    /**
     * function to solve linear equation with cramer method
     *
     * @param a : linear equation in an augmented n*(n+1) matrix
     */
    public static void cramer(Matrix a, String outputFile) {
        int n = a.getRow();
        int m = a.getCol();

        // Kasus matrix salah ukuran (tidak bisa dilanjut)
        if (m != n + 1) {
            Util.printW(outputFile, "Tidak dapat menggunakan metode Cramer: Matrix harus berukuran n * (n+1)");
            return;
        }

        // Pisahkan matrix A dengan b
        Matrix A = new Matrix(n, n);
        Matrix b = new Matrix(n, 1);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                A.setElmt(a.getElmt(i, j), i, j);
            }
            b.setElmt(a.getElmt(i, n), i, 0);
        }

        // Kasus determinan A = 0 (tidak bisa dilanjut karena pembangian dengan 0)
        double detA = Util.determinan(A);
        if (detA == 0) {
            Util.printW(outputFile, "Tidak dapat menggunakan metode Cramer: determinan = 0, tidak dapat melakukan pembagian");
            return;
        }

        double[] solusi = new double[n];
        for (int col = 0; col < n; col++) {
            Matrix Ax = new Matrix(n, n);
            // copy A ke Ax
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    Ax.setElmt(A.getElmt(i, j), i, j);
                }
            }
            // ganti kolom col dengan b
            for (int i = 0; i < n; i++) {
                Ax.setElmt(b.getElmt(i, 0), i, col);
            }

            // perhitungan determinan Ax [A1,A2,...] & solusi
            double detAx = Util.determinan(Ax);
            solusi[col] = detAx / detA;
        }

            Util.printSolution(solusi, outputFile);
    }

    /**
     * function to solve linear equation with inverse method
     *
     * @param a : linear equation in an augmented n*(n+1) matrix
     */
    public static void matrixBalikan(Matrix a, String outputFile) {
        int n = a.getRow();
        int m = a.getCol();

        // Kasus matrix salah ukuran (tidak bisa dilanjut)
        if (m != n + 1) {
            Util.printW(outputFile, "Tidak dapat menggunakan metode matriks balikan: Matrix harus berukuran n * (n+1)");
            return;
        }

        // Pisahkan matrix A dengan b
        Matrix A = new Matrix(n, n);
        Matrix b = new Matrix(n, 1);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m-1; j++) {
                A.setElmt(a.getElmt(i, j), i, j);
            }
            b.setElmt(a.getElmt(i, m-1), i, 0);
        }
        // Util.writeFileMatrix(outputFile, A, true);

        // Kasus determinan a = 0 (tidak bisa dilanjut karena pembangian dengan 0)
        double det = Util.determinan(A);
        if (det == 0) {
            Util.printW(outputFile, "Tidak dapat menggunakan metode matriks balikan: determinan = 0, SPL tidak memiliki solusi unik");
            return;
        }
        // Util.writeFileMatrix(outputFile, A, true);

        // Hitung A^-1
        Matrix Ainv = Invers.augment(A);
        // Util.writeFileMatrix(outputFile, A, true);
        // Util.writeFileMatrix(outputFile, Ainv, true);
        // Util.writeFileMatrix(outputFile, b, true);
        
        // Hitung X = A^-1 * B
        Matrix x = Matrix.multiplyMatrix(Ainv, b);
        // Util.writeFileMatrix(outputFile, x, true);

        double[] solusi = new double[n];
        for (int i = 0; i < n; i++) {
            solusi[i] = x.getElmt(i, 0);
        }

        Util.printSolution(solusi, outputFile);
    }

    /**
     * Menampilkan bentuk persamaan linear dari matriks augmented hasil Gauss
     *
     * @param a : matriks augmented setelah eliminasi Gauss
     */
    public static void printPersamaan(Matrix a) {
        int n = a.getRow();
        int m = a.getCol() - 1; // kolom terakhir = konstanta

        System.out.println("Hasil eliminasi dalam bentuk persamaan linear:");
        for (int i = 0; i < n; i++) {
            StringBuilder persamaan = new StringBuilder();
            boolean adaKoefisien = false;

            for (int j = 0; j < m; j++) {
                double coef = a.getElmt(i, j);

                if (Math.abs(coef) > EPSILON) {
                    adaKoefisien = true;

                    // tanda + atau -
                    if (persamaan.length() > 0) {
                        if (coef >= 0) persamaan.append(" + ");
                        else persamaan.append(" - ");
                    } else if (coef < 0) {
                        persamaan.append("-");
                    }

                    // nilai koefisien (tanpa 1)
                    double absCoef = Math.abs(coef);
                    if (Math.abs(absCoef - 1.0) > EPSILON)
                        persamaan.append(String.format("%.4f", absCoef));

                    // variabel xi
                    persamaan.append("x").append(j + 1);
                }
            }

            // konstanta di sisi kanan
            double konst = a.getElmt(i, m);
            if (adaKoefisien) {
                persamaan.append(" = ").append(String.format("%.4f", konst));
                System.out.println(persamaan);
            } else if (Math.abs(konst) > EPSILON) {
                // baris seperti [0 0 0 | c] (tidak konsisten)
                System.out.printf("0 = %.4f (tidak konsisten)\n", konst);
            }
        }
    }

    /**
     * function to show linear equation solution from the gauss-Jordan method
     *
     * @param a : reduced row echelon form matrix
     */
    public static void solveFromReduced(Matrix a, String outputFile) {
        int n = a.getRow();
        int m = a.getCol() - 1; // jumlah variabel = kolom - 1

        boolean[] isFreeVar = new boolean[m];
        Arrays.fill(isFreeVar, true);

        // Cek baris dengan pivot dan tandai variabel yang bukan bebas
        for (int i = 0; i < n; i++) {
            int pivotCol = -1;
            for (int j = 0; j < m; j++) {
                if (Math.abs(a.getElmt(i, j)) > 1e-9) {
                    pivotCol = j;
                    isFreeVar[j] = false;
                    break;
                }
            }
        }

        // Cek apakah ada baris yang 0 semua kecuali konstanta (=> tidak ada solusi)
        for (int i = 0; i < n; i++) {
            boolean allZero = true;
            for (int j = 0; j < m; j++) {
                if (Math.abs(a.getElmt(i, j)) > 1e-9) {
                    allZero = false;
                    break;
                }
            }
            if (allZero && Math.abs(a.getElmt(i, m)) > 1e-9) {
                Util.printW(outputFile, "Sistem tidak memiliki solusi.\n");
                return;
            }
        }

        // Jika semua variabel sudah punya pivot => solusi unik
        boolean hasFree = false;
        for (boolean free : isFreeVar) if (free) hasFree = true;

        if (!hasFree) {
            double[] sol = new double[m];
            for (int i = 0; i < n; i++) {
                int pivotCol = -1;
                for (int j = 0; j < m; j++) {
                    if (Math.abs(a.getElmt(i, j)) > 1e-9) {
                        pivotCol = j;
                        break;
                    }
                }
                if (pivotCol != -1)
                    sol[pivotCol] = a.getElmt(i, m);
            }
            Util.printW(outputFile, "Sistem memiliki solusi unik:\n");
            for (int i = 0; i < m; i++) {
                Util.printW(outputFile, String.format("x%d = %.3f\n", i + 1, sol[i]));
            }
        } else {
            Util.printW(outputFile, "Sistem memiliki banyak solusi (parametrik):\n");
            // tampilkan solusi dalam bentuk parametrik
            for (int i = 0; i < m; i++) {
                if (!isFreeVar[i]) {
                    // x_i = konstanta - (koefisien * variabel bebas)
                    StringBuilder expr = new StringBuilder();
                    double konst = 0.0;
                    int rowWithPivot = -1;

                    // cari baris dengan pivot di kolom ini
                    for (int r = 0; r < n; r++) {
                        if (Math.abs(a.getElmt(r, i) - 1.0) < 1e-9) {
                            rowWithPivot = r;
                            break;
                        }
                    }

                    if (rowWithPivot != -1) {
                        konst = a.getElmt(rowWithPivot, m);
                        expr.append(String.format("%.3f", konst));

                        for (int j = 0; j < m; j++) {
                            if (isFreeVar[j] && Math.abs(a.getElmt(rowWithPivot, j)) > 1e-9) {
                                double coef = -a.getElmt(rowWithPivot, j);
                                if (coef >= 0) expr.append(" + ");
                                else expr.append(" - ");
                                expr.append(String.format("%.3f", Math.abs(coef)))
                                        .append("s").append(j + 1);
                            }
                        }

                        Util.printW(outputFile, String.format("x" + (i + 1) + " = " + expr));
                    }
                } else {
                    Util.printW(outputFile, String.format("x" + (i + 1) + " = s" + (i + 1) + " (variabel bebas)"));
                }
            }
        }
    }

// GUI ADDITION //
    public static class GaussStep {
            private final Matrix matrix;
            private final int activeRow;
            private final String operationDescription;

            public GaussStep(Matrix matrix, int activeRow, String operationDescription) {
                this.matrix = new Matrix(matrix); // salinan supaya tidak berubah di luar
                this.activeRow = activeRow;
                this.operationDescription = operationDescription;
            }

            public Matrix getMatrix() { return matrix; }
            public int getActiveRow() { return activeRow; }
            public String getOperationDescription() { return operationDescription; }
            
    }

    public static List<GaussStep> gaussJordanWithSteps(Matrix A) {
        Matrix m = new Matrix(A); // salinan supaya A tidak berubah
        List<GaussStep> steps = new ArrayList<>();

        // --- Forward elimination ---
        for (int i = 0; i < m.getRow(); i++) {
            // Jika pivot nol → swap
            if (m.getElmt(i, i) == 0) {
                for (int r = i; r < m.getRow(); r++) {
                    if (m.getElmt(r, i) != 0) {
                        Util.swapRows(m, i, r);
                        steps.add(new GaussStep(new Matrix(m), i, "Swap R" + (i+1) + " ↔ R" + (r+1)));
                        break;
                    }
                }
            }

            Util.normalisasiMatrix(m, i);
            steps.add(new GaussStep(new Matrix(m), i, "Normalize R" + (i+1)));

            eliminateBelow(m, i, steps);
        }

        // --- Cek apakah ada solusi ---
        if (isTidakAdaSolusi(m)) {
            steps.add(new GaussStep(new Matrix(m), -1, "Tidak ada solusi."));
            return steps;
        }

        // --- Backward elimination (reduksi ke atas) ---
        for (int i = m.getRow() - 1; i >= 0; i--) {
            if (Math.abs(m.getElmt(i, i)) < EPSILON) continue;
            eliminateAbove(m, i, steps);
        }

        // --- Simpan hasil akhir ---
        steps.add(new GaussStep(new Matrix(m), -1, "Matriks dalam bentuk RREF (Selesai)"));

        return steps;
    }


    public static List<GaussStep> gaussWithSteps(Matrix A) {
        List<GaussStep> steps = new ArrayList<>();

        for (int i = 0; i < A.getRow(); i++) {
            if (A.getElmt(i, i) == 0) {
                for (int r = i; r < A.getRow(); r++) {
                    if (A.getElmt(r, i) != 0) {
                        Util.swapRows(A, i, r);
                        steps.add(new GaussStep(A, i, "Swap R" + (i+1) + " ↔ R" + (r+1)));
                        break;
                    }
                }
            }

            Util.normalisasiMatrix(A, i);
            steps.add(new GaussStep(A, i, "Normalisasi R" + (i+1)));

            eliminateBelow(A, i, steps);
        }

        return steps;
    }

    
    private static void eliminateBelow(Matrix a, int i, List<GaussStep> steps) {
        for (int j = i + 1; j < a.getRow(); j++) {
            double pengali = a.getElmt(j, i);
            if (Math.abs(pengali) > EPSILON) {
                for (int k = 0; k < a.getCol(); k++) {
                    a.setElmt(a.getElmt(j, k) - (pengali * a.getElmt(i, k)), j, k);
                }
                steps.add(new GaussStep(a, j, "R" + (j+1) + " ← R" + (j+1) + " - (" + pengali + ")·R" + (i+1)));
            }
        }
    }

    private static void eliminateAbove(Matrix a, int i, List<GaussStep> steps) {
    for (int j = i - 1; j >= 0; j--) {
        double pengali = a.getElmt(j, i);
        if (Math.abs(pengali) > EPSILON) {
            for (int k = 0; k < a.getCol(); k++) {
                a.setElmt(a.getElmt(j, k) - (pengali * a.getElmt(i, k)), j, k);
            }
            steps.add(new GaussStep(a, j, "R" + (j+1) + " ← R" + (j+1) + " - (" + pengali + ")·R" + (i+1)));
        }
    }
}


    public static String solveFromReducedToString(Matrix a) {
        StringBuilder sb = new StringBuilder();
        int n = a.getRow();
        int m = a.getCol() - 1; // kolom terakhir = konstanta
        boolean[] isFreeVar = new boolean[m];
        Arrays.fill(isFreeVar, true);

        // Deteksi pivot untuk tiap baris
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (Math.abs(a.getElmt(i, j)) > 1e-9) {
                    isFreeVar[j] = false;
                    break;
                }
            }
        }

        // Cek baris inkonsisten (semua 0 kecuali konstanta)
        for (int i = 0; i < n; i++) {
            boolean allZero = true;
            for (int j = 0; j < m; j++) {
                if (Math.abs(a.getElmt(i, j)) > 1e-9) {
                    allZero = false;
                    break;
                }
            }
            if (allZero && Math.abs(a.getElmt(i, m)) > 1e-9) {
                sb.append("Sistem tidak memiliki solusi.\n");
                return sb.toString();
            }
        }

        // Cek apakah ada variabel bebas
        boolean hasFree = false;
        for (boolean free : isFreeVar)
            if (free) hasFree = true;

        // Jika tidak ada variabel bebas → solusi unik
        if (!hasFree) {
            double[] sol = new double[m];
            for (int i = n - 1; i >= 0; i--) {
                int pivotCol = -1;
                for (int j = 0; j < m; j++) {
                    if (Math.abs(a.getElmt(i, j)) > 1e-9) {
                        pivotCol = j;
                        break;
                    }
                }
                if (pivotCol != -1) {
                    double sum = a.getElmt(i, m);
                    for (int j = pivotCol + 1; j < m; j++) {
                        sum -= a.getElmt(i, j) * sol[j];
                    }
                    sol[pivotCol] = sum / a.getElmt(i, pivotCol);
                }
            }
            sb.append("Sistem memiliki solusi unik:\n");
            for (int i = 0; i < m; i++) {
                sb.append(String.format("x%d = %.6f\n", i + 1, sol[i]));
            }
        } else {
            // Solusi parametrik
            sb.append("Sistem memiliki banyak solusi (parametrik):\n");
            for (int i = 0; i < m; i++) {
                if (!isFreeVar[i]) {
                    StringBuilder expr = new StringBuilder();
                    double konst = 0.0;
                    int rowWithPivot = -1;
                    for (int r = 0; r < n; r++) {
                        if (Math.abs(a.getElmt(r, i) - 1.0) < 1e-9) {
                            rowWithPivot = r;
                            break;
                        }
                    }
                    if (rowWithPivot != -1) {
                        konst = a.getElmt(rowWithPivot, m);
                        expr.append(String.format("%.6f", konst));
                        for (int j = 0; j < m; j++) {
                            if (isFreeVar[j] && Math.abs(a.getElmt(rowWithPivot, j)) > 1e-9) {
                                double coef = -a.getElmt(rowWithPivot, j);
                                expr.append(coef >= 0 ? " + " : " - ");
                                expr.append(String.format("%.6f", Math.abs(coef)))
                                    .append("t").append(j + 1);
                            }
                        }
                        sb.append(String.format("x%d = %s\n", i + 1, expr));
                    }
                } else {
                    sb.append(String.format("x%d = t%d (variabel bebas)\n", i + 1, i + 1));
                }
            }
        }

        return sb.toString();
    }




}


// GUI ADDITION //

