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
        return this.getRow();
    }

    int getCol(){
        return this.getCol();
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
        this.mat = new float[row][this.getCol()];
    }

    void setCol(int col){
        this.kolom = col;
        this.mat = new float[this.getRow()][col];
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
        for (int i = 0; i < augmented.getRow(); i++) {
            for (int j = 0; j < augmented.getCol(); j++) {
                if (j>=a.getCol()) {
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
        for (i = 0; i<this.getRow(); i++){
            for (j = 0; j< this.getCol(); j++){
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
        float[][] temp = new float[this.getCol()][this.getRow()];
        for (int i = 0; i < this.getRow(); i++) {
            for (int j = 0; j < this.getCol(); j++) {
                temp[j][i] = this.getElmt(i, j);
            }
        }

        int oldBaris = this.getRow();
        setRow(this.getCol());
        setCol(oldBaris);

        for (int i = 0; i < this.getRow(); i++) {
            for (int j = 0; j < this.getCol(); j++) {
                this.mat[i][j] = temp[i][j];
                setElmt(temp[i][j], i, j);
            }
        }
    }

    //OPERATOR LANJUTAN
    

    //DEFINISI SETARA JIKA TIDAK ADA INVERSE
}
