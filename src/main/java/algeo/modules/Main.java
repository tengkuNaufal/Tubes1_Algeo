package algeo.modules;

public class Main {

    public static void main(String[] args){

        Matrix M = new Matrix();
        M.isiMatrix();
        //M.gauss();
        Matrix inversed = M.inverse(M);
        inversed.tulisMatrix(inversed.baris,inversed.kolom);
    }
}
