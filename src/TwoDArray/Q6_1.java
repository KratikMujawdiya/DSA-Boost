package TwoDArray;

public class Q6_1 {

    //------------------->Brute force approach
    public static void markRow(int matrix[][],int i){
        for(int j=0; j<matrix[0].length; j++){
            if(matrix[i][j]!=0){
                matrix[i][j]=-1;
            }
        }
    }
    public static void markCol(int matrix[][],int j){
        for(int i=0; i<matrix.length; i++){
            if(matrix[i][j]!=0){
                matrix[i][j]=-1;
            }
        }
    }
    public static void setZeroes(int[][] matrix) {
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j]==0){
                    markRow(matrix,i);
                    markCol(matrix,j);
                }
            }
        }
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j]==-1){
                   matrix[i][j]=0;
                }
            }
        }
    }
    public static void printMatrix(int matrix[][]){
        for (int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int matrix[][] = {{0,1,2,0},{3,4,5,2},{1,3,1,5}};
        setZeroes(matrix);
        printMatrix(matrix);
        //Time Complexity: O((N*M)*(N + M)) + O(N*M), where N = no. of rows in the
        // matrix and M = no. of columns in the matrix.
        //Space Complexity:o(1)
    }
}
