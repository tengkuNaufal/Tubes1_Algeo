package algeo.modules;

public class Determinan {
    public static double reduksi(Matrix a_) {
        Matrix a = Util.copyMatrix(a_);
        if (!a.isSquare()) {
            System.out.println("Matrix harus persegi!");
            return 0;
        }
        int swap = 0;
        for (int i = 0; i < a.getRow(); i++) {
            if (a.getElmt(i, i) == 0) {
                boolean swapped = false;
                for (int r = i + 1; r < a.getRow(); r++) {
                    if (a.getElmt(r, i) != 0) {
                        Util.swapRows(a, i, r);
                        swap++;
                        swapped = true;
                        break;
                    }
                }
                if (!swapped) {
                    return 0.0;
                }
            }
            for (int j = i + 1; j < a.getRow(); j++) {
                double pengali = a.getElmt(j, i) / a.getElmt(i, i);
                if (a.getElmt(j, i) != 0) {
                    if (a.getRow() < 12 && a.getCol() < 12) {
                        a.printMatrix();
                    }
                    for (int k = 0; k < a.getCol(); k++) {
                        a.setElmt(a.getElmt(j, k) - (pengali * a.getElmt(i, k)), j, k);
                    }
                    if (a.getRow() < 12 && a.getCol() < 12) {
                        System.out.println("        |");
                        System.out.println("        |");
                        System.out.printf("        |  R%d - %fR%d -> R%d\n", j + 1, pengali, i + 1, j + 1);
                        System.out.println("        |");
                        System.out.println("        V");
                        a.printMatrix();
                        System.out.println();
                    }
                }
            }
        }
        double sum = a.getElmt(0, 0);
        for (int i = 1; i < a.getRow(); i++) {
            sum *= a.getDiagonalElmt(i);
        }
        if (sum == 0.0) {
            // System.out.println("Matrix Singular!");
            return sum;
        }
        System.out.printf("((-1)^(%d)).", swap);
        boolean printed = false;
        for (int i = 1; i < a.getRow(); i++) {
            if (printed) {
                System.out.printf(".(%.3f)", a.getDiagonalElmt(i));
            } else {
                System.out.printf("(%.3f)", a.getDiagonalElmt(i));
                printed = true;
            }
        }
        if ((swap % 2) == 0) {
            System.out.printf("= %.3f\n", sum);
            return sum;
        } else {
            System.out.printf("= %.3f\n", -sum);
            return -sum;
        }

    }

        public static double ekspansi(Matrix m_){
        Matrix m = Util.copyMatrix(m_);
        if (!m.isSquare()) {
            System.out.println("Matrix harus persegi!");
            return 0;
        }
        if      (m.getRow() == 1) return m.getElmt(0, 0);
        else if (m.getRow() == 2) return (m.getElmt(0,0)*m.getElmt(1, 1)) - (m.getElmt(0,1)*m.getElmt(1, 0));

        double sum = 0;
        int maxRow[] = Util.findMax0Row(m);
        int maxCol[] = Util.findMax0Col(m);
        if (maxRow[1] > maxCol[1]){
            int row = maxRow[0];
            for (int i = 0; i < m.getCol(); i++){
                if (m.getElmt(row, i) == 0) continue;
                sum += m.getElmt(row, i)*Util.kofaktor(m, row, i);
            }
        } else {
            int col = maxCol[0];
            for (int i = 0; i < m.getRow(); i++){
                if (m.getElmt(i, col) == 0) continue;
                sum += m.getElmt(i, col)*Util.kofaktor(m, i, col);
            }
        }
        if (sum == 0.0) {
            // System.out.println("Matrix Singular!");
        }
        return sum;
    }
}
