package algeo.modules;
import java.util.Scanner;

public class Matrix {
    Scanner in = new Scanner(System.in);

    //ATRIBUT
    private int rows;
    private int cols;
    private double[][] mat = new double[1001][1001];

    //KONSTRUKTOR
    public Matrix(){
        this.rows = 0;
        this.cols = 0;
    }

    public Matrix(int b, int k){
        this.rows = b;
        this.cols = k;
        this.mat = new double[b][k];
    }

    // GUI ADDITION //
    public Matrix(Matrix other) {
    this.rows = other.rows;
    this.cols = other.cols;
    this.mat = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                this.mat[i][j] = other.mat[i][j];
            }
        }
    }
    // GUI ADDITION //
    


    //GETTER
    public int getRow(){
        return this.rows;
    }

    public int getCol(){
        return this.cols;
    }

    public double getElmt(int m, int n){
        return this.mat[m][n];
    }

    public double getDiagonalElmt(int i){
        return this.mat[i][i];
    }

    //SETTER
    public void setRow(int row){
        this.rows= row;
        this.mat = new double[row][this.getCol()];
    }

    public void setCol(int col){
        this.cols = col;
        this.mat = new double[this.getRow()][col];
    }

    public void setElmt(double a, int i, int j){
        this.mat[i][j]= a;
    }

    //INPUT
    public static Matrix readMatrix(Scanner in){
        System.out.print("Masukkan jumlah baris: ");
        int row = in.nextInt();
        System.out.print("Masukkan jumlah kolom: ");
        int col = in.nextInt();

        Matrix m = new Matrix(row, col);
        System.out.println("Masukkan elemen matriks (" + row + "x" + col + "):");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                String input = in.next();
                if (input.contains("/")){    //error jika pembilang atau penyebut == null
                    String[] frac = input.split("/");
                    m.setElmt((Double.parseDouble(frac[0])) / (Double.parseDouble(frac[1])), i, j);
                }
                else if (input.contains(",")){ //error jika pembilang atau penyebut == null
                    String[] comma = input.split(",");
                    m.setElmt((Double.parseDouble(comma[0])) + (Double.parseDouble(comma[1])/10), i, j);
                }
                else m.setElmt(Double.parseDouble(input), i, j);
            }
        }
        return m;
    }

    public static Matrix readMatrixRegresi(Scanner in, int n, int k){
        int row = n+1;
        int col = k+1;

        Matrix m = new Matrix(row, col);
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (i != row-1 || j ==0){
                    String input = in.next();
                    if (input.contains("/")){    //error jika pembilang atau penyebut == null
                        String[] frac = input.split("/");
                        m.setElmt((Double.parseDouble(frac[0])) / (Double.parseDouble(frac[1])), i, j);
                    }
                    else if (input.contains(",")){ //error jika pembilang atau penyebut == null
                        String[] comma = input.split(",");
                        m.setElmt((Double.parseDouble(comma[0])) + (Double.parseDouble(comma[1])/10), i, j);
                    }
                    else m.setElmt(Double.parseDouble(input), i, j);
                } else {
                    m.setElmt(0, i, j);
                }
            }
        }
        return m;
    }

    //OUTPUT
    public void printMatrix(){
        int i,j;
        for (i = 0; i<this.getRow(); i++){
            for (j = 0; j< this.getCol(); j++){
                System.out.printf("%.3f ", this.getElmt(i,j));
            }
            System.out.println();
        }
    }

    //PREDIKAT
    public boolean isSquare(){
        return this.getRow()==this.getCol();
    }

    public boolean isIdentity(){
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

    public boolean isMatrixSizeEqual(Matrix other){
        return (this.getRow()==other.getRow()) && (this.getCol()==other.getCol());
    }

    public boolean isMatrixEqual(Matrix other){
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

    public boolean isSymmetric(){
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
    public static Matrix addMatrix(Matrix a, Matrix b){
        Matrix result = new Matrix(a.getRow(), a.getCol());
        for (int i = 0; i< a.getRow(); i++){
            for (int j=0; j< a.getCol(); j++){
                result.setElmt(a.getElmt(i, j)+b.getElmt(i, j), i, j);
            }
        }
        return result;
    }

    public static Matrix subtractMatrix(Matrix a, Matrix b){
        Matrix result = new Matrix(a.getRow(), a.getCol());
        for (int i = 0; i< a.getRow(); i++){
            for (int j=0; j< a.getCol(); j++){
                result.setElmt(a.getElmt(i, j)-b.getElmt(i, j), i, j);
            }
        }
        return result;
    }

    public static Matrix multiplyMatrix(Matrix a, Matrix b){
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

    public static void multiplyMatrixPrint(Matrix a, Matrix b){
        double result=0;
        System.out.printf("y = ");
        for (int i = 0; i< a.getRow(); i++){
            for (int j=0; j< b.getCol(); j++){
                boolean first = true;
                for (int k = 0 ; k < a.getCol(); k++){
                    result += a.getElmt(i, k)* b.getElmt(k, j);
                    if (Math.abs(a.getElmt(i, k)* b.getElmt(k, j))>0){
                        if (!first){
                            if (a.getElmt(i, k)* b.getElmt(k, j)>0){
                                System.out.printf(" + ");
                                System.out.printf("%.3f", Math.abs(a.getElmt(i, k)* b.getElmt(k, j)));
                            } else{
                                System.out.printf(" - ");
                                System.out.printf("%.3f", Math.abs(a.getElmt(i, k)* b.getElmt(k, j)));
                            }
                        }
                        else System.out.printf("%.3f", a.getElmt(i, k)* b.getElmt(k, j));
                        first = false;
                    }

                }
            }
            System.out.print(" = ");
            System.out.print(result);
            System.out.println(" ");
        }
    }

    public static Matrix multMatrixByK(double k, Matrix a){
        Matrix result = new Matrix(a.getRow(), a.getCol());
        for (int i = 0; i< a.getRow(); i++){
            for (int j=0; j< a.getCol(); j++){
                result.setElmt(a.getElmt(i, j)*k, i, j);
            }
        }
        return result;
    }

    public static Matrix transpose(Matrix a) {
        Matrix result = new Matrix(a.getCol(), a.getRow());
        for (int i = 0; i < a.getRow(); i++) {
            for (int j = 0; j < a.getCol(); j++) {
                result.setElmt(a.getElmt(i, j), j, i);
            }
        }
        return result;
    }
    
}
