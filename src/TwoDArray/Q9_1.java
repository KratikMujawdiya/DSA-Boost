package TwoDArray;

public class Q9_1 {
    public static void rotateMetrix(int matrix[][]){

        //--------------->Brute force approach

        //----------------->All will be n*n matrix

        int n = matrix.length;
        int rotated[][] = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                rotated[j][n - i - 1] = matrix[i][j];
            }
        }
        for(int i=0; i<rotated.length; i++){
            for(int j=0; j<rotated[0].length; j++){
                System.out.print(rotated[i][j]+" ");
            }
            System.out.println();
        }
        //Time complexity:O(N2)
        //Space complexity:O(N2)
        /*
              {5,1,9,11},
              {2,4,8,10},
              {13,3,6,7},
              {15,14,12,16}

              {15,13,2,5},
              {14,3,4,1},
              {12,6,8,9},
              {16,7,10,11}
         */
    }
//    public static void printMatrix(int mat[][]){
//        System.out.println("Before:-");
//        for(int i=0; i<mat.length; i++){
//            for(int j=0; j<mat[0].length; j++){
//                System.out.print(mat[i][j]+" ");
//            }
//            System.out.println();
//        }
//    }
    public static void main(String[] args) {
        int matrix[][] ={{5,1,9,11},
                {2,4,8,10},
                {13,3,6,7},
                {15,14,12,16}};
        rotateMetrix(matrix);
        //printMatrix(matrix);
    }
}
