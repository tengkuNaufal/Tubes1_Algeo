package algeo.modules;

public class Spl {
    public static boolean isTidakAdaSolusi(Matrix a){
        int i,j;
        for (i = 0; i<a.getRow(); i++){
            boolean baris0 = true;
            for (j = 0; j< a.getCol(); j++) {
                if (j < a.getCol() - 1) {
                    if (a.getElmt(i, j) != 0) {
                        baris0 = false;
                        break;
                    }
                } else {
                    if (a.getElmt(i, j) != 0 && baris0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean isSolusiBanyak(Matrix a) {
        int rank = a.getRow() - countZeroRows(a);
        int variabel = a.getCol() - 1;
        return variabel > rank;
    }

    public static int countZeroRows(Matrix a){
        int i,j;
        int sum=0;
        for (i = 0; i<a.getRow(); i++){
            boolean baris0 = true;
            for (j = 0; j< a.getCol(); j++){
                if (a.getElmt(i, j)!=0){
                    baris0 = false;
                    break;
                }
            }
            if (baris0){
                sum++;
            }
        }
        return sum;
    }

    // normalisasi -> 0 kan
    public static void swapBaris(Matrix a, int n, int m){
        for (int j=0; j<a.getCol(); j++){
            float temp = a.getElmt(n, j);
            a.setElmt( a.getElmt(m, j), n, j);
            a.setElmt(temp, m, j);
        }
    }

    public static void normalisasiMatrix(Matrix a, int i) {
        if (a.getElmt(i, i)!=0 && a.getElmt(i, i)!=1) {
            float pembagi = a.getElmt(i, i);
            for (int j = 0; j < a.kolom; j++) {
                 a.setElmt(a.getElmt(i, j)/pembagi, i, j);
            }
        }
    }

    public static void eliminateBelow(Matrix a, int i){
        for (int j = i+1; j<a.getRow(); j++){
            float pengali = a.getElmt(j, i);
            if (a.getElmt(j, i)!=0) {
                for (int k = 0; k < a.getCol(); k++) {
                    a.setElmt(a.getElmt(j, k) - (pengali*a.getElmt(i, k)), j, k);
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
                        swapBaris(A, i, r);
                        break;
                    }
                }
            }
            normalisasiMatrix(A, i);
            A.tulisMatrix(A.getRow(),A.getCol());
            System.out.println(" ");
            eliminateBelow(A, i);
            A.tulisMatrix(A.getRow(),A.getCol());
            System.out.println(" ");
        }
    }

    public static void gaussJordan(Matrix A){
        for (int i = 0; i < A.getRow(); i++) {
            if (A.getElmt(i, i)==0) {
                for (int r = i; r<A.getRow(); r++) {
                    if (A.getElmt(r, i)==0) {
                        swapBaris(A, i, r);
                        break;
                    }
                }
            }
            normalisasiMatrix(A, i);
            A.tulisMatrix(A.getRow(),A.getCol());
            System.out.println(" ");
            eliminateBelow(A, i);
            A.tulisMatrix(A.getCol(),A.getCol());
            System.out.println(" ");
        }

        if (!isTidakAdaSolusi(A)){
            for (int i = 1; i < A.kolom-1; i++){
                eliminateAbove(A,i);
                A.tulisMatrix(A.baris,A.kolom);
                System.out.println(" ");
            }
        }
        else{
            System.out.println("Tidak ada solusi");
        }

    }

    Matrix inverse(Matrix a){
        Matrix inverse = new Matrix(a.baris, a.kolom);
        Matrix m = new Matrix(a.baris, a.kolom);
        Matrix I = m.identity(a.baris);
        Matrix n = new Matrix(0,0);
        Matrix aug = n.augmented(a,I);
        gaussJordan(aug);

        for (int i = 0; i < a.baris; i++){
            for (int j = 0 ; j< a.kolom; j++){
                inverse.mat[i][j]= aug.mat[i][j+a.kolom];
            }
        }

        return inverse;
    }
}
