package algeo.modules;

import java.util.*;

public class Regresi {
    static Scanner scan = new Scanner(System.in);
    //Pre-kondisi : Matrix a adalah matrix sesuai persamaan dan matrix b adalah matrix hasil (nilai y)
    public static Matrix normalEquation(Matrix a, Matrix b){
        Matrix result = Matrix.multiplyMatrix(Matrix.multiplyMatrix(Invers.augment(Matrix.multiplyMatrix(Matrix.transpose(a), a)), Matrix.transpose(a)), b);
        result.printMatrix(result.getRow(),  result.getCol());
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

    public static void Regression(int n, int k){
        Matrix a = new Matrix(n,k);
        Matrix b = new Matrix(n,1);
        for (int i=0; i<n;i++){
            for(int j=0; j<k+1; j++){
                if (j == k){
                    b.setElmt(scan.nextDouble(), i, 0);
                } else {
                    a.setElmt(scan.nextDouble(), i, j);
                }
            }
        }
        int m = scan.nextInt();
        if (m==1){
            Matrix M = normalEquation(a,b);
            M.printMatrix(m+1,0);
        }
        else {
            Matrix X = normalEquation(buildDesignMatrix(a,m),b);
            X.printMatrix(m+1,0);
        }

    }

    public static void printPolinom(Matrix a, int m, int k){
        if (k == 1){
            for (int i = 0; i<= m; i++){
                if (i== 0){
                    System.out.printf("%.3f ", a.getElmt(i,0));
                }
                else if (i==1){
                    if (a.getElmt(i,0)>0){
                        System.out.printf("+%.3fx ", a.getElmt(i,0));
                    }
                    else {
                        System.out.printf("%.3fx ", a.getElmt(i, 0));
                    }
                }
                else {
                    if (a.getElmt(i,0)>0){
                       System.out.printf("+%.3fx^%d ", a.getElmt(i,0), i);
                    }
                    else {
                        System.out.printf("%.3fx^%d ", a.getElmt(i, 0), i);
                    }
                }
            }
        }
    }
}
