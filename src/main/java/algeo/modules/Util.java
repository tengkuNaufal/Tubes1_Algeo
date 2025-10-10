package algeo.modules;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;

public class Util {
    public static Matrix readFileM(String name){
        try{
            File f = new File(name);
            Scanner sc = new Scanner(f);
            ArrayList<ArrayList<Double>> mtemp = new ArrayList<>();
            while (sc.hasNextLine()){
                String line = sc.nextLine();
                if (line.isEmpty()) continue;
                String[] parse = line.split("\\s+");

                ArrayList<Double> row = new ArrayList<>();
                for (int i = 0; i < parse.length; i++){
                    if (parse[i].contains("/")){    //error jika pembilang atau penyebut == null
                        String[] frac = parse[i].split("/");
                        row.add((Double.parseDouble(frac[0])) / (Double.parseDouble(frac[1])));
                    }
                    else if (parse[i].contains(",")){ //error jika pembilang atau penyebut == null
                        String[] comma = parse[i].split(",");
                        row.add((Double.parseDouble(comma[0])) + (Double.parseDouble(comma[1])/10));
                    }
                    else row.add(Double.parseDouble(parse[i]));
                }
                mtemp.add(row);
            }
            int rows = mtemp.size(), cols = mtemp.get(0).size();
            Matrix m = new Matrix(rows, cols);
            for (int i = 0; i < rows; i++){
                for (int j = 0; j < cols; j++){
                    m.setElmt(mtemp.get(i).get(j), i, j);
                }
            }
            sc.close();
            return m;
        }
        catch (FileNotFoundException e){
            System.out.printf("File dengan nama %s tidak ditemukan.\n", name);
            return null;
        }
    }

    public static Matrix readFileMRegression(String name) {
        try {
            File f = new File(name);
            Scanner sc = new Scanner(f);

            ArrayList<ArrayList<Double>> mtemp = new ArrayList<>();

            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parse = line.split("\\s+");
                ArrayList<Double> row = new ArrayList<>();
                for (String s : parse) {
                    if (s.contains("/")){    //error jika pembilang atau penyebut == null
                        String[] frac = s.split("/");
                        row.add((Double.parseDouble(frac[0])) / (Double.parseDouble(frac[1])));
                    }
                    else if (s.contains(",")){ //error jika pembilang atau penyebut == null
                        String[] comma = s.split(",");
                        row.add((Double.parseDouble(comma[0])) + (Double.parseDouble(comma[1])/10));
                    }
                    else row.add(Double.parseDouble(s));
                }
                mtemp.add(row);
            }

            sc.close();

            if (mtemp.isEmpty()) {
                System.out.println("File kosong atau tidak mengandung data matriks.");
                return null;
            }

            // Ambil jumlah kolom dari baris pertama
            int cols = mtemp.get(0).size();
            int rows = mtemp.size();

            // Ambil baris terakhir (nilai m)
            ArrayList<Double> lastRow = mtemp.get(rows - 1);

            if (lastRow.size() == 1) {
                // Jika hanya berisi 1 angka (m)
                double m = lastRow.get(0);
                ArrayList<Double> modifiedLastRow = new ArrayList<>();

                // Kolom pertama isi m, sisanya nol
                modifiedLastRow.add(m);
                for (int j = 1; j < cols; j++) {
                    modifiedLastRow.add(0.0);
                }

                mtemp.set(rows - 1, modifiedLastRow);
            } else if (lastRow.size() != cols) {
                System.out.println("Format file tidak konsisten: jumlah kolom tidak sama.");
                return null;
            }

            // Buat matrix hasil akhir
            Matrix matrix = new Matrix(rows, cols);
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    matrix.setElmt(mtemp.get(i).get(j), i, j);
                }
            }

            return matrix;

        } catch (FileNotFoundException e) {
            System.out.printf("File dengan nama %s tidak ditemukan.\n", name);
            return null;
        } catch (NumberFormatException e) {
            System.out.println("File mengandung nilai non-numerik yang tidak valid.");
            return null;
        }
    }

    public static void writeFile(String fileName, String message, boolean isAppendFile){
        try{
            FileWriter target = new FileWriter(fileName, isAppendFile);
            target.write(message);
            target.close();
        }
        catch (IOException e){
            System.out.printf("Terjadi error pada file.\n", e.getMessage());
        }
    }

    public static void writeFileMatrix(String fileName, Matrix M, boolean isAppendFile){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < M.getRow(); i++){
            for (int j = 0; j < M.getCol(); j++){
                sb.append(formatADBK(M.getElmt(i, j)));
                if (j == M.getCol()-1) sb.append("\n");
                else sb.append(" ");
            }
        }
        writeFile(fileName, sb.toString(), isAppendFile);
    }

    public static void writeFileMatrixRegresi(String fileName, Matrix M, boolean isAppendFile){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < M.getRow()-1; i++){
            for (int j = 0; j < M.getCol(); j++){
                sb.append(formatADBK(M.getElmt(i, j)));
                if (j == M.getCol()-1) sb.append("\n");
                else sb.append(" ");
            }
        }
        sb.append(M.getElmt(M.getRow()-1, 0) + "\n");
        writeFile(fileName, sb.toString(), isAppendFile);
    }

    public static void printW(String fileName, String msg){
        System.out.print(msg);
        if (fileName != null) writeFile(fileName, msg, true);
    }

    public static void resetFile(String fileName){
        try{
            FileWriter target = new FileWriter(fileName);
            target.write("");
            target.close();
        } catch (IOException e){
            System.out.printf("Terjadi error pada file\n", e.getMessage());
        }
    }

    public static void copyFile(String sourceFile, String targetFile){
        try{
            File source = new File(sourceFile);
            Scanner sc = new Scanner(source);
            while (sc.hasNextLine()){
                String line = sc.nextLine();
                writeFile(targetFile, line + "\n", true);
            }
        } catch (IOException e){
            System.out.printf("Terjadi error pada file\n", e.getMessage());
        }


    }

    public static String formatADBK(Double d){
        if (d == Math.floor(d)) return d.toString();
        else return String.format("%.3f", d).replace(',', '.');
    }

    public static int countZeroRows(Matrix a){
        int i,j;
        int sum=0;
        for (i = 0; i<a.getRow(); i++){
            boolean rows0 = true;
            for (j = 0; j< a.getCol(); j++){
                if (a.getElmt(i, j)!=0){
                    rows0 = false;
                    break;
                }
            }
            if (rows0){
                sum++;
            }
        }
        return sum;
    }

    /**
     * function to swap rows in elementary row operations process
     *
     * @param a : processed matrix
     * @param n : first row index to swap
     * @param m : second row index to swap
     */
    public static void swapRows(Matrix a, int n, int m){
        for (int j=0; j<a.getCol(); j++){
            double temp = a.getElmt(n, j);
            a.setElmt( a.getElmt(m, j), n, j);
            a.setElmt(temp, m, j);
        }
        System.out.println("        |");
        System.out.println("        |");
        System.out.printf("        |  R%d <-> R%d\n", n+1, m+1);
        System.out.println("        |");
        System.out.println("        V");
        a.printMatrix();
        System.out.println();

    }

    /**
     * function to normalized row in elementary row operations process
     *
     * @param a : processed matrix
     * @param i : target row index
     */
    public static void normalisasiMatrix(Matrix a, int i) {
        if (a.getElmt(i, i)!=0 && a.getElmt(i, i)!=1) {
            double pembagi = a.getElmt(i, i);
            for (int j = 0; j < a.getCol(); j++) {
                 a.setElmt(a.getElmt(i, j)/pembagi, i, j);
            }
            if (a.getRow() <12 && a.getCol() <12) {
                System.out.println("        |");
                System.out.println("        |");
                System.out.printf("        |  R%d/%f -> R%d\n", i + 1, pembagi, i+1);
                System.out.println("        |");
                System.out.println("        V");
                a.printMatrix();
                System.out.println();
            }
        }
    }

    /**
     * function to generate identity matrix with n rows and n columns
     *
     * @param n : identity matrix size
     */
    public static Matrix identity(int n) {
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

    /**
     * function to generate concatenate matrix a and b
     *
     * @param a : first processed matrix
     * @param b : second processed matrix
     */
    public static Matrix augmented(Matrix a, Matrix b){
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

    public static Matrix copyMatrix(Matrix m){
        Matrix n = new Matrix(m.getRow(), m.getCol());
        for (int i = 0; i < m.getRow(); i++){
            for (int j = 0; j < m.getCol(); j++){
                n.setElmt(m.getElmt(i, j), i, j);
            }
        }
        return n;
    }

    public static double determinan(Matrix m){ //fungsi agar determinan menggunakan lebih sedikit waktu
        if (m.getRow() <= 3) return Determinan.ekspansi(m);
        else return Determinan.reduksi(m);
    }

    public static double minor(Matrix m, int r, int c){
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
    public static double kofaktor(Matrix m, int r, int c){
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

    public static double powdouble(double x, int n){
        double pow = 1;
        for (int i = 0; i < n; i++) pow *= x;
        return pow;
    }

    public static void printSolution(double[] solusi, String outputFile) {
        for (int i = 0; i < solusi.length; i++) {
            Util.printW(outputFile, "x" + (i+1) + " = " + solusi[i] + "\n");
        }
    }

    public static void printPersPolinom(double[] solusi, String outputFile){
        boolean isFirst = true;
        Util.printW(outputFile, "f(x) = ");
        for (int i = solusi.length-1; i >= 0; i--) {
            if (solusi[i] == 0) continue;
            else{
                if (isFirst) {
                    isFirst = false;
                    if (solusi[i] < 0) Util.printW(outputFile, "-");
                }
                else if (solusi[i] > 0) Util.printW(outputFile, " + ");
                else Util.printW(outputFile, " - ");
                if (i == 0) Util.printW(outputFile, String.format("%s", Util.formatADBK(Math.abs(solusi[i]))));
                else if (i == 1) Util.printW(outputFile, String.format("%sx", Util.formatADBK(Math.abs(solusi[i]))));
                else Util.printW(outputFile, String.format("%sx^%d", Util.formatADBK(Math.abs(solusi[i])), i));
            }
        }
        Util.printW(outputFile, "\n");
    }

    public static void functionPers(double[] pers){
        Scanner in = new Scanner(System.in);
        String line = "";
        while (!line.equalsIgnoreCase("q")){
            try{
                line = in.nextLine();
                double x;
                if (line.contains("/")){    //error jika pembilang atau penyebut == null
                        String[] frac = line.split("/");
                        x = ((Double.parseDouble(frac[0])) / (Double.parseDouble(frac[1])));
                    }
                    else if (line.contains(",")){ //error jika pembilang atau penyebut == null
                        String[] comma = line.split(",");
                        x = ((Double.parseDouble(comma[0])) + (Double.parseDouble(comma[1])/10));
                    }
                    else x = (Double.parseDouble(line));
                double result = 0;
                for (int i = 0; i < pers.length; i++){
                    result += pers[i]*(powdouble(x, i));
                }
                System.out.printf("f(%s) = %s\n", Util.formatADBK(x), Util.formatADBK(result));
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan");
            }
        }
        
    }

    public static double maxDomainInterpolasi(Matrix m){
        double max = m.getElmt(0, 0);
        for (int i = 1; i < m.getRow(); i++){
            if (m.getElmt(i, 0) > max) max = m.getElmt(i, 0);
        }
        return max;
    }

    public static double minDomainInterpolasi(Matrix m){
        double min = m.getElmt(0, 0);
        for (int i = 1; i < m.getRow(); i++){
            if (m.getElmt(i, 0) < min) min = m.getElmt(i, 0);
        }
        return min;
    }
}