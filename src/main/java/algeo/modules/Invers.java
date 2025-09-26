package algeo.modules;

public class Invers {
    public static Matrix inverse(Matrix a){
        Matrix inverse = new Matrix(a.baris, a.kolom);
        Matrix I = Util.identity(a.baris);
        Matrix aug = Util.augmented(a,I);
        Spl.gaussJordan(aug);

        for (int i = 0; i < a.baris; i++){
            for (int j = 0 ; j< a.kolom; j++){
                inverse.mat[i][j]= aug.mat[i][j+a.kolom];
            }
        }

        return inverse;
    }

    public static Matrix adjoin(Matrix m){
        float k = Util.determinan(m);
        Matrix n = new Matrix(m.getRow(),m.getCol());
        for (int i = 0; i < n.getRow(); i++){
            for (int j = 0; j < n.getCol(); j++){
                n.setElmt(Util.kofaktor(m, i, j)/k, i, j);
            }
        }
        n.transpose();
        return n;
    }
}
