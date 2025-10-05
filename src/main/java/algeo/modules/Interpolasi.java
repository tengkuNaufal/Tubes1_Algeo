package algeo.modules;

public class Interpolasi {
    public static float[] polinomial(Matrix m){
        Matrix n = new Matrix(m.getRow(), m.getRow()+1);
        for (int i = 0; i < n.getCol(); i++){
            for (int j = 0; j < n.getCol(); j++){
                if(j == n.getCol()-1) n.setElmt(m.getElmt(i, 1), i, j);
                else n.setElmt(Util.powFloat(m.getElmt(i, 0), j), i, j);
            }
        }
        m.printMatrix(n.getRow(), n.getCol());
        Spl.gauss(n);
        float[] result = Spl.solveEquationUnique(n); //butuh fungsi untuk mencari persamaan
        return result; //ganti jadi hasil persamaan
    }

     public static void bezierSpline(Matrix pt) {
        int n = pt.getRow() - 1;
        // Validasi jumlah titik
        if (pt.getRow() < 4) {
            System.out.println("Jumlah titik minimal 4 untuk spline Bezier kubik.");
            return;
        }

        // Matriks hasil untuk koordinat x dan y
        float[][] Bx = new float[n + 1][1];
        float[][] By = new float[n + 1][1];

        // Titik awal dan akhir
        Bx[0][0] = pt.getElmt(0, 0);
        By[0][0] = pt.getElmt(0, 1);
        Bx[n][0] = pt.getElmt(n, 0);
        By[n][0] = pt.getElmt(n, 1);

        // Jumlah titik kontrol yang dicari (n-1)
        int num = n - 1;

        // Bentuk augmented matrix untuk koordinat X
        Matrix Ax = new Matrix(num, num + 1);
        Matrix Ay = new Matrix(num, num + 1);

        // Inisialisasi matriks tridiagonal (A)
        for (int i = 0; i < num; i++) {
            for (int j = 0; j < num; j++) {
                Ax.setElmt(0, i, j);
                Ay.setElmt(0, i, j);
            }
        }

        // Pengisian diagonal 
        for (int i = 0; i < num; i++) {
            if (i > 0) {
                Ax.setElmt(1, i, i - 1);
                Ay.setElmt(1, i, i - 1);
            }
            Ax.setElmt(4, i, i);
            Ay.setElmt(4, i, i);
            if (i < num - 1) {
                Ax.setElmt(1, i, i + 1);
                Ay.setElmt(1, i, i + 1);
            }
        }

        // Mengisi kolom terakhir untuk X dan Y
        for (int i = 0; i < num; i++) {
            float rx, ry;

            if (i == 0) {
                rx = 6 * pt.getElmt(1, 0) - pt.getElmt(0, 0);
                ry = 6 * pt.getElmt(1, 1) - pt.getElmt(0, 1);
            } else if (i == num - 1) {
                rx = 6 * pt.getElmt(n - 1, 0) - pt.getElmt(n, 0);
                ry = 6 * pt.getElmt(n - 1, 1) - pt.getElmt(n, 1);
            } else {
                rx = 6 * pt.getElmt(i + 1, 0);
                ry = 6 * pt.getElmt(i + 1, 1);
            }

            Ax.setElmt(rx, i, num);
            Ay.setElmt(ry, i, num);
        }

        // Penyelesaian menggunakan Gauss–Jordan
        System.out.println("Menyelesaikan sistem untuk koordinat X:");
        Spl.gaussJordan(Ax);
        System.out.println("Menyelesaikan sistem untuk koordinat Y:");
        Spl.gaussJordan(Ay);

        // Ambil hasil (Bi)
        for (int i = 1; i < n; i++) {
            Bx[i][0] = Ax.getElmt(i - 1, num);
            By[i][0] = Ay.getElmt(i - 1, num);
        }

        // Hitung titik kontrol Pi dan Qi+1 untuk tiap segmen
        System.out.println("\nTitik kontrol Bezier per segmen:");
        for (int i = 0; i < n; i++) {
            float Px = (2.0f / 3.0f) * Bx[i][0] + (1.0f / 3.0f) * Bx[i + 1][0];
            float Py = (2.0f / 3.0f) * By[i][0] + (1.0f / 3.0f) * By[i + 1][0];
            float Qx = (1.0f / 3.0f) * Bx[i][0] + (2.0f / 3.0f) * Bx[i + 1][0];
            float Qy = (1.0f / 3.0f) * By[i][0] + (2.0f / 3.0f) * By[i + 1][0];

            System.out.printf(
                "Segmen %d: (%.3f, %.3f), (%.3f, %.3f), (%.3f, %.3f), (%.3f, %.3f)%n",
                i + 1,
                pt.getElmt(i, 0), pt.getElmt(i, 1),
                Px, Py,
                Qx, Qy,
                pt.getElmt(i + 1, 0), pt.getElmt(i + 1, 1)
            );
        }
    }
}
