package algeo.modules;

public class Main {

    public static void main(String[] args){

        Matrix M = new Matrix(4,4);
        M.isiMatrix();
        // System.out.printf("%f\n", Determinan.ekspansi(M));
        (Invers.adjoin(M)).tulisMatrix(M.getCol(), M.getRow());
        // System.out.printf("%f\n", Util.kofaktor(M, 0, 0));
        //M.gauss();=
    }
}
