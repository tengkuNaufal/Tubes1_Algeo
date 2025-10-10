package algeo.modules;

import java.util.*;

public class Regresi {
    static Scanner scan = new Scanner(System.in);
    //Pre-kondisi : Matrix a adalah matrix sesuai persamaan dan matrix b adalah matrix hasil (nilai y)
    public static Matrix normalEquation(Matrix a, Matrix b){
        Matrix result = Matrix.multiplyMatrix(Matrix.multiplyMatrix(Invers.augment(Matrix.multiplyMatrix(Matrix.transpose(a), a)), Matrix.transpose(a)), b);
        result.printMatrix();
        return result;
    }
    // Generate semua kombinasi eksponen monomial
    private static void generateExponents(int p, int d, int idx, int remaining, int[] current, List<int[]> result) {
        if (idx == p) {
            if (remaining == 0) {
                result.add(current.clone());
            }
            return;
        }
        for (int i = 0; i <= remaining; i++) {
            current[idx] = i;
            generateExponents(p, d, idx + 1, remaining - i, current, result);
        }
    }

    private static List<int[]> getExponentCombinations(int p, int d) {
        List<int[]> result = new ArrayList<>();
        for (int deg = 0; deg <= d; deg++) {
            generateExponents(p, deg, 0, deg, new int[p], result);
        }
        return result;
    }

    // Bangun matriks desain untuk polinomial berganda
    private static Matrix buildDesignMatrix(Matrix a, int degree) {
        int n = a.getRow();
        int p = a.getCol();
        List<int[]> exps = getExponentCombinations(p, degree);
        int m = exps.size();

        Matrix X = new Matrix(n, m);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int[] exp = exps.get(j);
                double val = 1.0;
                for (int k = 0; k < p; k++) {
                    val *= Math.pow(a.getElmt(i, k), exp[k]);
                }
                X.setElmt(val, i, j);
            }
        }
        return X;
    }

    public static void Regression(int n, int k, Matrix A) {
        Matrix a = new Matrix(n,k);
        Matrix b = new Matrix(n,1);
        for (int i=0; i<n;i++){
            for(int j=0; j<k+1; j++){
                if (j == k){
                    b.setElmt(A.getElmt(i,j), i, 0);
                } else {
                    a.setElmt(A.getElmt(i,j), i, j);
                }
            }
        }
        int m = (int) A.getElmt(n, 0);
        List<int[]> exps = getExponentCombinations(k, m);
        if (m==1){
            Matrix M = normalEquation(a,b);
            printPolynomialEquation(M, exps);
        }
        else {
            Matrix X = normalEquation(buildDesignMatrix(a,m),b);
            printPolynomialEquation(X, exps);
        }

    }

    private static void printPolynomialEquation(Matrix coeffs, List<int[]> exps) {
        System.out.print("Persamaan regresi: y = ");
        boolean first = true;

        for (int i = 0; i < coeffs.getRow(); i++) {
            double c = coeffs.getElmt(i, 0);
            int[] exp = exps.get(i);

            if (Math.abs(c) < 1e-10) continue; // lewati koefisien nol

            if (!first) {
                if (c >= 0) System.out.print(" + ");
                else System.out.print(" - ");
            } else {
                if (c < 0) System.out.print("-");
                first = false;
            }

            System.out.printf("%.3f", Math.abs(c));

            // tampilkan variabel yang eksponennya > 0
            for (int j = 0; j < exp.length; j++) {
                if (exp[j] > 0) {
                    System.out.print("*x" + (j + 1));
                    if (exp[j] > 1) System.out.print("^" + exp[j]);
                }
            }
        }
        System.out.println();
    }
}
