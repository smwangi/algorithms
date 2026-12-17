package matrix;

import java.util.Arrays;

public class RotateImage {
    public static void main(String[] args) {
        int[][] a = {{1, 2, 3},{4, 5, 6},{7, 8, 9}};
        Arrays.stream(rotateImage(a)).forEach(x -> System.out.println( Arrays.toString(x)));
    }

    static int[][] rotateImage(int[][]a){
        int rowLen = a.length;
        int colLen = rowLen == 0 ? 0 : a[0].length;

        // A clockwise turn maps each source row to a column, starting at the right.
        int[][] temp = new int[colLen][rowLen];
        for (int i = 0; i < rowLen; i++){
            for(int j = 0; j< colLen;j++){
                temp[j][rowLen - 1 - i] = a[i][j];
            }
        }
        return temp;
    }
}
