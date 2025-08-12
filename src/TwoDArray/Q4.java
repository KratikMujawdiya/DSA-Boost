package TwoDArray;

public class Q4 {
    public static void transposeMatrix(int matrix[][]){

        //----------------->Brute force approach

        /* int transposeArr[][]=new int[matrix.length][matrix[0].length];
        for (int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                transposeArr[i][j]=matrix[j][i];
            }
        }
        for (int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                System.out.print(transposeArr[i][j]+" ");
            }
            System.out.println();
        }*/

        //Time Complexity:O(N2)
        //Space Complexity:O(N2)

        //-------------->Optimized approach

        for (int i=0; i<matrix.length; i++){
            for(int j=i+1; j<matrix[0].length; j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        for (int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println( );
        }

        //Time Complexity:O(N2)
        //Space Complexity:O(1)

    }
    public static void main(String[] args) {
         int arr[][]={{2,4,6},{1,3,5},{5,11,13}};
         transposeMatrix(arr);
    }
}
