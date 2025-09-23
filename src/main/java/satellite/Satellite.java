package satellite;

import java.awt.*;
import java.io.*;
import java.util.*;

public class Satellite {

    static int[][] oldImage;
    static int[][] newImage;
    static int noOfRows, noOfCols;


    public static void main(String[] args) {
        try {
           // {read from input.txt}
            BufferedReader reader = new BufferedReader(new FileReader("input.txt"));
            noOfRows = Integer.parseInt(reader.readLine().trim());
            noOfCols = Integer.parseInt(reader.readLine().trim());

            oldImage = new int[noOfRows][noOfCols];
            newImage = new int[noOfRows][noOfCols];

            // {read both images}
            oldImage = getImage(reader);
            newImage = getImage(reader);

            reader.close();

            // {determine upper corner}
            int x1 = determineUpperRowCorner();
            int y1 = determineUpperColCorner();

            // {determine lower corner}
            int x2 = determineLowerRowCorner();
            int y2 = determineLowerColCorner();

            // {output}
            if (x1 > x2 || y1 > y2) {
                System.out.println("The two images are the same");
            } else {
                x1++; x2++; y1++; y2++;
                System.out.println(x1 + " " + y1 + " " + (x2) + " " + (y2));
            }

        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
        }
    }

    // {getImage to replace getOldImage and getNewImage}
    public static int[][] getImage(BufferedReader reader) throws IOException {
        int[][] image = new int[noOfRows][noOfCols];
        for(int row = 0; row < noOfRows; row++) {
            String[] parts = reader.readLine().trim().split("\\s+");
            for(int col = 0; col < noOfCols; col++) {
                image[row][col] = Integer.parseInt(parts[col]);
            }
        }
        return image;
    }

    // {determine upper corner}
    public static int determineUpperRowCorner() {
        int a = 0;
        while(a < noOfRows && equalRows(a))
            a++;
        return a;
    }

    public static int determineUpperColCorner() {
        int a =0;
        while(a < noOfCols && equalCols(a))
            a++;
        return a;
    }

    // {dtermine lower corner}
    public static int determineLowerRowCorner() {
        int a = noOfRows - 1;
        while (a >= 0 && equalRows(a))
            a--;
        return a;
    }

    public static int determineLowerColCorner() {
        int a = noOfCols - 1;
        while (a >= 0 && equalCols(a))
            a--;
        return a;
    }

    // {check if a row is equal in both images}
    public static boolean equalRows(int row) {
        for (int col = 0; col < noOfCols; col++) {
            if (oldImage[row][col] != newImage[row][col]) {
                return false;
            }
        }
        return true;
    }

    // {check if a column is equal in both images}
    public static boolean equalCols(int col) {
        for (int row = 0; row < noOfRows; row++) {
            if (oldImage[row][col] != newImage[row][col]) {
                return false;
            }
        }
        return true;
    }
}