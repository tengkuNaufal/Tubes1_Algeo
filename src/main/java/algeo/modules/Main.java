package algeo.modules;

public class Main {

    public static void main(String[] args){

        //Matrix M = new Matrix(3,2);
        //M.readMatrix();
        //Matrix M1 = new Matrix(3,1);
        //M1.readMatrix();
        // System.out.printf("%f\n", Determinan.ekspansi(M));
        //Matrix M2 = Regresi.normalEquation(M,M1);
        //M2.printMatrix(3,1);
        // System.out.printf("%f\n", Util.kofaktor(M, 0, 0));
        //M.gauss();=
        int n = 6;
        int k = 1;
        Regresi.Regression(n,k);
    }
}
