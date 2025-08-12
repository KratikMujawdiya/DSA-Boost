package TwoDArray;

import java.util.Arrays;

public class Q6_2 {

    //------------------->Better approach
    public static void setZeroes(int matrix[][]){
        int rowArr[]=new int[matrix.length];
        int colArr[]=new int[matrix[0].length];
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j]==0){
                    rowArr[i]=1;
                    colArr[j]=1;
                }
            }
        }
        System.out.println(Arrays.toString(rowArr));
        System.out.println(Arrays.toString(colArr));
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(rowArr[i]==1||colArr[j]==1){
                    matrix[i][j]=0;
                }
            }
        }
        /* Time Complexity: O(2*(N*M)), where N = no. of rows in
            the matrix and M = no. of columns in the matrix.
            Space Complexity:O(1)
         */
    }
    public static void printMatrix(int matrix[][]){
        for (int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int matrix[][] = {{0,1,2,0},{3,4,5,2},{1,3,1,5}};
        setZeroes(matrix);
        printMatrix(matrix);
    }
}
