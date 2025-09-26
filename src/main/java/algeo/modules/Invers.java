package algeo.modules;

public class Invers {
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
