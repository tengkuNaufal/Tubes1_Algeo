package algeo.modules;

public class Determinan {
    public static float reduksi(Matrix a){
        int swap = 0;
        for (int i = 0; i < a.getRow(); i++) {
            if (a.getElmt(i, i)==0) {
                for (int r = i; r<a.getRow(); r++) {
                    if (a.getElmt(r, i)!=0) {
                        Spl.swapBaris(a, i, r);
                        swap++;
                        break;
                    }
                }
            }
            Spl.eliminateBelow(a, i);
            a.tulisMatrix(a.getRow(),a.getCol());
            System.out.println(" ");
        }
        float sum = a.getElmt(0, 0);
        for (int i = 1; i < a.getRow(); i++) {
            sum *= a.getDiagonalElmt(i);
        }

        if ((swap % 2 )== 0) {
            return sum;
        } else return -sum;

    }
}
