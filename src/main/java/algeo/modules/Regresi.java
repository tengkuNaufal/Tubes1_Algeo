package algeo.modules;

import java.util.Scanner;

public class Regresi {
    static Scanner scan = new Scanner(System.in);
    //Pre-kondisi : Matrix a adalah matrix sesuai persamaan dan matrix b adalah matrix hasil (nilai y)
    public static Matrix normalEquation(Matrix a, Matrix b){
        Matrix transpose = Matrix.transpose(a);
        Matrix result = Matrix.multiplyMatrix(Matrix.multiplyMatrix(Invers.augment(Matrix.multiplyMatrix(transpose, a)), transpose), b);
        result.printMatrix(result.getRow(),  result.getCol());
        return result;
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
        if (k>=2 && m==1){
            Matrix M = normalEquation(a,b);
            M.printMatrix(m+1,0);
        }
        else {
            Matrix P = new Matrix(n,m+1);
            for (int i = 0; i < P.rows; i++) {
                for (int j = 0; j < P.cols; j++) {
                    P.setElmt(Math.pow(a.getElmt(i,0), j), i, j);
                }
            }
            Matrix Q = normalEquation(P,b);
            Q.printMatrix(m+1,0);
        }
    }
}
