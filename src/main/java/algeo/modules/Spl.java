package algeo.modules;

import java.util.Arrays;

public class Spl {
    private static final double EPSILON = 1e-9;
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

    public static void eliminateBelow(Matrix a, int i){
        for (int j = i + 1; j < a.getRow(); j++){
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

    public static void eliminateAbove(Matrix a, int i){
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

    public static void gauss(Matrix A){
        for (int i = 0; i < A.getRow(); i++) {
            if (A.getElmt(i, i)==0) {
                for (int r = i; r<A.getRow(); r++) {
                    if (A.getElmt(r, i)!=0) {
                        Util.swapRows(A, i, r);
                        break;
                    }
                }
            }
            Util.normalisasiMatrix(A, i);
            A.printMatrix();
            System.out.println(" ");
            eliminateBelow(A, i);
            A.printMatrix();
            System.out.println(" ");
        }
    }

    public static void gaussJordan(Matrix A){
        for (int i = 0; i < A.getRow(); i++) {
            if (A.getElmt(i, i)==0) {
                for (int r = i; r<A.getRow(); r++) {
                    if (A.getElmt(r, i)!=0) {
                        Util.swapRows(A, i, r);
                        break;
                    }
                }
            }
            Util.normalisasiMatrix(A, i);
            A.printMatrix();
            System.out.println(" ");
            eliminateBelow(A, i);
            A.printMatrix();
            System.out.println(" ");
        }

        if (!isTidakAdaSolusi(A)){
            for (int i = A.getRow() - 1; i >= 0; i--) {
                eliminateAbove(A,i);
                A.printMatrix();
                System.out.println(" ");
            }
        }
        else{
            System.out.println("Tidak ada solusi");
        }

    }

    // Mencetak hasil SPL dari matriks augmented yang sudah dalam bentuk eselon baris tereduksi (RREF)
    public static void solveFromReduced(Matrix a) {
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
                System.out.println("Sistem tidak memiliki solusi.");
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
            System.out.println("Sistem memiliki solusi unik:");
            for (int i = 0; i < m; i++) {
                System.out.printf("x%d = %.6f\n", i + 1, sol[i]);
            }
        } else {
            System.out.println("Sistem memiliki banyak solusi (parametrik):");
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
                        expr.append(String.format("%.6f", konst));

                        for (int j = 0; j < m; j++) {
                            if (isFreeVar[j] && Math.abs(a.getElmt(rowWithPivot, j)) > 1e-9) {
                                double coef = -a.getElmt(rowWithPivot, j);
                                if (coef >= 0) expr.append(" + ");
                                else expr.append(" - ");
                                expr.append(String.format("%.6f", Math.abs(coef)))
                                        .append("t").append(j + 1);
                            }
                        }

                        System.out.println("x" + (i + 1) + " = " + expr);
                    }
                } else {
                    System.out.println("x" + (i + 1) + " = t" + (i + 1) + " (variabel bebas)");
                }
            }
        }
    }

}
