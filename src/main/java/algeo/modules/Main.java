package algeo.modules;

public class Main {

    public static void main(String[] args){

        Matrix M = new Matrix(4,4);
        M.readMatrix();
        // System.out.printf("%f\n", Determinan.ekspansi(M));
        (Invers.adjoin(M)).printMatrix(M.getCol(), M.getRow());
        // System.out.printf("%f\n", Util.kofaktor(M, 0, 0));
        //M.gauss();=
    }
}
