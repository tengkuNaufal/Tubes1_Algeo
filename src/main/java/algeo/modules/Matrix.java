package algeo.modules;
import java.util.Scanner;

public class Matrix {
    Scanner in = new Scanner(System.in);
    int baris;
    int kolom;
    float[][] mat = new float[10][10];

    //KONSTRUKTOR
    Matrix() {
        int i,j;
        for (i = 0; i<10; i++){
            for (j = 0; j< 10; j++){
                this.mat[i][j]=0;
            }
        }
    }

    void isiMatrix(){
        System.out.println("Baris: ");
        this.baris = in.nextInt();
        System.out.println("Kolom: ");
        this.kolom = in.nextInt();
        int i,j;
        for (i = 0; i<this.baris; i++){
            for (j = 0; j< this.kolom; j++){
                this.mat[i][j]= in.nextInt();
            }
        }
    }

    Matrix identity(int n) {
        Matrix I = new Matrix();
        I.baris = n;
        I.kolom = n;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    I.mat[i][j] = 1;
                } else {
                    I.mat[i][j] = 0;
                }
            }
        }
        return I;
    }

    Matrix augmented(Matrix a, Matrix b){
        Matrix augmented = new Matrix();
        augmented.baris = a.baris;
        augmented.kolom = a.kolom+b.kolom;
        for (int i = 0; i < augmented.baris; i++) {
            for (int j = 0; j < augmented.kolom; j++) {
                if (j>=a.kolom) {
                    augmented.mat[i][j] = b.mat[i][j-a.kolom];
                }
                else {
                    augmented.mat[i][j] = a.mat[i][j];
                }

            }
        }
        return augmented;
    }

    //OUTPUT
    void tulisMatrix(int M, int N){
        int i,j;
        for (i = 0; i<M; i++){
            for (j = 0; j< N; j++){
                System.out.printf("%f ", this.mat[i][j]);
            }
            System.out.println();
        }
    }

    //METHOD
    //OPERASI PADA MATRIX
    void transpose() {
        float[][] temp = new float[this.kolom][this.baris];
        for (int i = 0; i < this.baris; i++) {
            for (int j = 0; j < this.kolom; j++) {
                temp[j][i] = this.mat[i][j];
            }
        }

        int oldBaris = this.baris;
        this.baris = this.kolom;
        this.kolom = oldBaris;

        for (int i = 0; i < this.baris; i++) {
            for (int j = 0; j < this.kolom; j++) {
                this.mat[i][j] = temp[i][j];
            }
        }
    }

    //PREDIKAT
    boolean isTidakAdaSolusi(){
        int i,j;
        for (i = 0; i<this.baris; i++){
            boolean baris0 = true;
            for (j = 0; j< this.kolom; j++) {
                if (j < this.kolom - 1) {
                    if (this.mat[i][j] != 0) {
                        baris0 = false;
                        break;
                    }
                } else {
                    if (this.mat[i][j] != 0 && baris0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean isSolusiBanyak() {
        int rank = this.baris - this.hitungBaris0();
        int variabel = this.kolom - 1;
        return variabel > rank;
    }

    //OPERATOR LANJUTAN
    int hitungBaris0(){
        int i,j;
        int sum=0;
        for (i = 0; i<this.baris; i++){
            boolean baris0 = true;
            for (j = 0; j< this.kolom; j++){
                if (this.mat[i][j]!=0){
                    baris0 = false;
                    break;
                }
            }
            if (baris0){
                sum++;
            }
        }
        return sum;
    }

    // normalisasi -> 0 kan
    void swapBaris(int n, int m){
        for (int j=0; j<this.kolom; j++){
            float temp = this.mat[n][j];
            this.mat[n][j] = this.mat[m][j];
            this.mat[m][j] = temp;
        }
    }

    void normalisasiMatrix(int i) {
        if (this.mat[i][i]!=0 && this.mat[i][i]!=1) {
            float pembagi = this.mat[i][i];
            for (int j = 0; j < this.kolom; j++) {
                 this.mat[i][j] = this.mat[i][j]/pembagi;
            }
        }
    }

    void Okan(int i){
        for (int j = i+1; j<this.baris; j++){
            float pengali = this.mat[j][i];
            if (this.mat[j][i]!=0) {
                for (int k = 0; k < this.kolom; k++) {
                    this.mat[j][k] = this.mat[j][k] - (pengali*this.mat[i][k]);
                }
            }
        }
    }

    void Okan2(int i){
        for (int j = 0; j<i; j++){
            float pengali = this.mat[j][i];
            if (this.mat[j][i]!=0) {
                for (int k = 0; k < this.kolom; k++) {
                    this.mat[j][k] = this.mat[j][k] - (pengali*this.mat[i][k]);
                }
            }
        }
    }

    void gauss(){
        for (int i = 0; i < this.baris; i++) {
            if (this.mat[i][i]==0) {
                for (int r = i; r<this.baris; r++) {
                    if (this.mat[r][i]!=0) {
                        swapBaris(i, r);
                        break;
                    }
                }
            }
            normalisasiMatrix(i);
            tulisMatrix(this.baris,this.kolom);
            System.out.println(" ");
            Okan(i);
            tulisMatrix(this.baris,this.kolom);
            System.out.println(" ");
        }
    }

    void gaussJordan(){
        for (int i = 0; i < this.baris; i++) {
            if (this.mat[i][i]==0) {
                for (int r = i; r<this.baris; r++) {
                    if (this.mat[r][i]!=0) {
                        swapBaris(i, r);
                        break;
                    }
                }
            }
            normalisasiMatrix(i);
            tulisMatrix(this.baris,this.kolom);
            System.out.println(" ");
            Okan(i);
            tulisMatrix(this.baris,this.kolom);
            System.out.println(" ");
        }

        if (!this.isTidakAdaSolusi()){
            for (int i = 1; i < this.kolom-1; i++){
                Okan2(i);
                tulisMatrix(this.baris,this.kolom);
                System.out.println(" ");
            }
        }
        else{
            System.out.println("Tidak ada solusi");
        }

    }

    float[] solveEquationUnique(){
        int n = this.baris;
        int m = this.kolom-1;
        float[] solusi =  new float[m];

        for (int i = n-1; i>=0; i--){
            float sum = this.mat[i][m];
            for (int j = i+1; j<m; j++){
                sum -= this.mat[i][j] * solusi[j];
            }
            solusi[i]= sum/this.mat[i][i];
        }
        return solusi;
    }

    Matrix inverse(Matrix a){
        Matrix inverse = new Matrix();
        Matrix m = new Matrix();
        inverse.baris = a.baris;
        inverse.kolom = a.kolom;
        Matrix I = m.identity(a.baris);
        Matrix n = new Matrix();
        Matrix aug = n.augmented(a,I);
        aug.gaussJordan();

        for (int i = 0; i < a.baris; i++){
            for (int j = 0 ; j< a.kolom; j++){
                inverse.mat[i][j]= aug.mat[i][j+a.kolom];
            }
        }

        return inverse;
    }

    //DEFINISI SETARA JIKA TIDAK ADA INVERSE
}
