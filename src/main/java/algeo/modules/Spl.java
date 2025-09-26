package algeo.modules;

public class Spl {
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
        for (int j = i + 1; j < a.getRow(); j++) {
        float pengali = a.getElmt(j, i) / a.getElmt(i, i); 
        if (Math.abs(pengali) > 1e-8) { 
            for (int k = i; k < a.getCol(); k++) { 
                a.setElmt(
                    a.getElmt(j, k) - pengali * a.getElmt(i, k),
                    j, k
                );
            }
        }
    }
    }

    public static void eliminateAbove(Matrix a, int i){
        for (int j = 0; j<i; j++){
            float pengali = a.getElmt(j, i);
            if (a.getElmt(j, i)!=0) {
                for (int k = 0; k < a.getCol(); k++) {
                    a.setElmt(a.getElmt(j, k) - (pengali*a.getElmt(i, k)), j, k);
                }
            }
        }
    }

    public static float[] solveEquationUnique(Matrix a){
        int n = a.getRow();
        int m = a.getCol()-1;
        float[] solusi =  new float[m];

        for (int i = n-1; i>=0; i--){
            float sum = a.getElmt(i, m);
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
            A.printMatrix(A.getRow(),A.getCol());
            System.out.println(" ");
            eliminateBelow(A, i);
            A.printMatrix(A.getRow(),A.getCol());
            System.out.println(" ");
        }
    }

    public static void gaussJordan(Matrix A){
        for (int i = 0; i < A.getRow(); i++) {
            if (A.getElmt(i, i)==0) {
                for (int r = i; r<A.getRow(); r++) {
                    if (A.getElmt(r, i)==0) {
                        Util.swapRows(A, i, r);
                        break;
                    }
                }
            }
            Util.normalisasiMatrix(A, i);
            A.printMatrix(A.getRow(),A.getCol());
            System.out.println(" ");
            eliminateBelow(A, i);
            A.printMatrix(A.getCol(),A.getCol());
            System.out.println(" ");
        }

        if (!isTidakAdaSolusi(A)){
            for (int i = 1; i < A.cols-1; i++){
                eliminateAbove(A,i);
                A.printMatrix(A.rows,A.cols);
                System.out.println(" ");
            }
        }
        else{
            System.out.println("Tidak ada solusi");
        }

    }
}
