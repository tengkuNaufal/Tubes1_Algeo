package algeo.modules;

public class Interpolasi {
    public static double[] polinomial(Matrix m){
        Matrix n = new Matrix(m.getRow(), m.getRow()+1);
        for (int i = 0; i < n.getCol(); i++){
            for (int j = 0; j < n.getCol(); j++){
                if(j == n.getCol()-1) n.setElmt(m.getElmt(i, 1), i, j);
                else n.setElmt(Util.powdouble(m.getElmt(i, 0), j), i, j);
            }
        }
        m.printMatrix(n.getRow(), n.getCol());
        Spl.gauss(n);
        double[] result = Spl.solveEquationUnique(n); //butuh fungsi untuk mencari persamaan
        return result; //ganti jadi hasil persamaan
    }
}
