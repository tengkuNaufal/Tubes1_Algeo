package algeo.modules;
import java.util.Scanner;

public class Matrix {
    Scanner in = new Scanner(System.in);

    //ATRIBUT
    int baris;
    int kolom;
    float[][] mat = new float[1001][1001];

    //KONSTRUKTOR
    Matrix(int b, int k){
        this.baris = b;
        this.kolom = k;
        int i,j;
        for (i = 0; i<b; i++){
            for (j = 0; j< k; j++){
                this.mat[i][j]=0;
            }
        }
    }

    //GETTER
    int getRow(){
        return this.baris;
    }

    int getCol(){
        return this.kolom;
    }

    float getElmt(int m, int n){
        return this.mat[m][n];
    }

    float getDiagonalElmt(int i){
        return this.mat[i][i];
    }

    //SETTER
    void setRow(int row){
        this.baris= row;
        this.mat = new float[row][this.kolom];
    }

    void setCol(int col){
        this.kolom = col;
        this.mat = new float[this.baris][col];
    }

    void setElmt(float a, int i, int j){
        this.mat[i][j]= a;
    }

    Matrix identity(int n) {
        Matrix I = new Matrix(n,n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    I.setElmt(1, i, j);
                } else {
                    I.setElmt(0, i, j);
                }
            }
        }
        return I;
    }

    Matrix augmented(Matrix a, Matrix b){
        Matrix augmented = new Matrix(a.getRow(), a.getCol() + b.getCol());
        for (int i = 0; i < augmented.baris; i++) {
            for (int j = 0; j < augmented.kolom; j++) {
                if (j>=a.kolom) {
                    augmented.setElmt(b.getElmt(i, j-a.getCol()), i, j);
                }
                else {
                    augmented.setElmt(a.getElmt(i, j), i, j);
                }
            }
        }
        return augmented;
    }

    //INPUT
    void isiMatrix(){
        int i,j;
        for (i = 0; i<this.baris; i++){
            for (j = 0; j< this.kolom; j++){
                this.mat[i][j]= in.nextInt();
            }
        }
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

    //PREDIKAT
    boolean isSquare(){
        return this.getRow()==this.getCol();
    }

    boolean isIdentity(){
        if (this.isSquare()){
            for (int i = 0; i< this.getRow(); i++){
                for (int j=0; j< this.getCol(); j++){
                    if (i==j){
                        if (this.getElmt(i, j)!=1) return false;
                    }
                    else{
                        if (this.getElmt(i, j)!=0) return false;
                    }
                }
            }
            return true;
        }
        else return false;
    }

    boolean isMatrixSizeEqual(Matrix other){
        return (this.getRow()==other.getRow()) && (this.getCol()==other.getCol());
    }

    boolean isMatrixEqual(Matrix other){
        if (this.isMatrixSizeEqual(other)){
            for (int i = 0; i< this.getRow(); i++){
                for (int j=0; j< this.getCol(); j++){
                    if (this.getElmt(i, j)!=other.getElmt(i, j)) return false;
                }
            }
            return true;
        }
        else return false;
    }

    boolean isSymmetric(){
        if (this.isSquare()){
            for (int i= 0; i<this.getRow();i++){
                for (int j= 0; j< i;j++){
                    if (getElmt(i, j)!=getElmt(j, i)) return false;
                }
            }
            return true;
        }
        return false;
    }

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
        int rank = this.baris - this.countZeroRows();
        int variabel = this.kolom - 1;
        return variabel > rank;
    }

    //OPERASI PADA MATRIX
    Matrix addMatrix(Matrix a, Matrix b){
        Matrix result = new Matrix(a.getRow(), a.getCol());
        for (int i = 0; i< a.getRow(); i++){
            for (int j=0; j< a.getCol(); j++){
                result.setElmt(a.getElmt(i, j)+b.getElmt(i, j), i, j);
            }
        }
        return result;
    }

    Matrix subtractMatrix(Matrix a, Matrix b){
        Matrix result = new Matrix(a.getRow(), a.getCol());
        for (int i = 0; i< a.getRow(); i++){
            for (int j=0; j< a.getCol(); j++){
                result.setElmt(a.getElmt(i, j)-b.getElmt(i, j), i, j);
            }
        }
        return result;
    }

    Matrix multiplyMatrix(Matrix a, Matrix b){
        Matrix result = new Matrix(a.getRow(), b.getCol());
        for (int i = 0; i< a.getRow(); i++){
            for (int j=0; j< b.getCol(); j++){
                for (int k = 0 ; k < a.getCol(); k++){
                    result.mat[i][j]+= a.getElmt(i, k)* b.getElmt(k, j);
                }
            }
        }
        return result;
    }

    Matrix multMatrixByK(int k, Matrix a){
        Matrix result = new Matrix(a.getRow(), a.getCol());
        for (int i = 0; i< a.getRow(); i++){
            for (int j=0; j< a.getCol(); j++){
                result.setElmt(a.getElmt(i, j)*k, i, j);
            }
        }
        return result;
    }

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

    //OPERATOR LANJUTAN
    int countZeroRows(){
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

    void eliminateBelow(int i){
        for (int j = i+1; j<this.baris; j++){
            float pengali = this.mat[j][i];
            if (this.mat[j][i]!=0) {
                for (int k = 0; k < this.kolom; k++) {
                    this.mat[j][k] = this.mat[j][k] - (pengali*this.mat[i][k]);
                }
            }
        }
    }

    void eliminateAbove(int i){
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
            eliminateBelow(i);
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
            eliminateBelow(i);
            tulisMatrix(this.baris,this.kolom);
            System.out.println(" ");
        }

        if (!this.isTidakAdaSolusi()){
            for (int i = 1; i < this.kolom-1; i++){
                eliminateAbove(i);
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
        Matrix inverse = new Matrix(a.baris, a.kolom);
        Matrix m = new Matrix(a.baris, a.kolom);
        Matrix I = m.identity(a.baris);
        Matrix n = new Matrix(0,0);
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
