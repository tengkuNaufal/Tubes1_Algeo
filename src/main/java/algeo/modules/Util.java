package algeo.modules;

public class Util {
    public static float determinan(Matrix m){ //fungsi agar determinan menggunakan lebih sedikit waktu
        if (m.getRow() <= 4) return Determinan.ekspansi(m);
        else return Determinan.reduksi(m);
    }

    public static float minor(Matrix m, int r, int c){
        Matrix n = new Matrix(m.getRow()-1,m.getRow()-1);

        int p = 0;
        for (int i = 0; i < m.getRow(); i++){
            if (i == r) continue;
            int q = 0;
            for (int j = 0; j < m.getCol(); j++){
                if (j == c) continue;
                n.setElmt(m.getElmt(i, j), p, q);
                q++;
            }
            p++;
        }
        return Determinan.ekspansi(n); //ganti jadi this.determinan(n) agar lebih efisien di matrix besar
    }
    public static float kofaktor(Matrix m, int r, int c){
        if((r+c) % 2 == 1) return (-1)*minor(m, r, c);
        else return minor(m, r, c);
    }
    
    public static int[] findMax0Row(Matrix m){ //return posisi max di [0] dan nilai max di [1]
        int max = 0, maxPos = 0, count = 0;
        for (int i = 0; i < m.getRow(); i++){
            for (int j = 0; j < m.getCol(); j++){
                if (m.getElmt(i,j) == 0) count++;
            }
            if (count > max){
                max = count;
                maxPos = i;
            }
            count = 0;
        }
        return new int[] {maxPos, max};
    }
        
    public static int[] findMax0Col(Matrix m){ //return posisi max di [0] dan nilai max di [1]
    int max = 0, maxPos = 0, count = 0;
    for (int i = 0; i < m.getRow(); i++){
        for (int j = 0; j < m.getCol(); j++){
            if (m.getElmt(j,i) == 0) count++;
            }
            if (count > max){
                max = count;
                maxPos = i;
            }
            count = 0;
        }
        return new int[] {maxPos, max};
    }
}