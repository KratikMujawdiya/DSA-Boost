package TwoDArray;

public class Q9_2 {
    public static void rotateMetrix(int mat[][]){
        //Step-1:Transpose of given matrix
        for(int i=0; i<mat.length; i++){
            for(int j=i+1; j<mat[0].length; j++){
                int temp=mat[i][j];
                mat[i][j]=mat[j][i];
                mat[j][i]=temp;
            }
        }
        int c=0;
        while (c<mat.length){
            int l=0;
            int r=mat[0].length-1;
            while (l<r){
                int temp=mat[c][l];
                mat[c][l]=mat[c][r];
                mat[c][r]=temp;
                l++;
                r--;
            }
            c++;
        }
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
    public static void printMatrix(int mat[][]){
        for(int i=0; i<mat.length; i++){
            for(int j=0; j<mat[0].length; j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
      int matrix[][] ={{5,1,9,11},
                       {2,4,8,10},
                       {13,3,6,7},
                      {15,14,12,16}};
      rotateMetrix(matrix);
      printMatrix(matrix);
    }
}
