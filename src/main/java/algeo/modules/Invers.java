package algeo.modules;

public class Invers {
    public static Matrix augment(Matrix a){
        Matrix inverse = new Matrix(a.getRow(), a.getCol());
        Matrix I = Util.identity(a.getRow());
        Matrix aug = Util.augmented(a,I);
        Spl.gaussJordan(aug);

        for (int i = 0; i < a.getRow(); i++){
            for (int j = 0 ; j< a.getCol(); j++){
                inverse.setElmt(aug.getElmt(i,j+a.getCol()), i, j);
            }
        }

        return inverse;
    }

    public static Matrix adjoin(Matrix m){
        double k = Util.determinan(m);
        Matrix n = new Matrix(m.getRow(),m.getCol());
        for (int i = 0; i < n.getRow(); i++){
            for (int j = 0; j < n.getCol(); j++){
                n.setElmt(Util.kofaktor(m, i, j)/k, i, j);
            }
        }
        n = Matrix.transpose(n);
        return n;
    }
}
