package TwoDArray;

public class Q5 {
    public static void diagonalSum(int mat[][]){

        //----------------->Brute force approach

        /* int primary_diagonal_sum=0;
        int secondary_diagonal_sum=0;
        for(int i=0; i<mat.length; i++){
            for(int j=0; j<mat[0].length; j++){
                 if(i==j){
                     primary_diagonal_sum=primary_diagonal_sum+mat[i][j];
                 }
                 if(j==mat[0].length-1-i){
                     secondary_diagonal_sum=secondary_diagonal_sum+mat[i][j];
                 }
            }
        }
        System.out.println("Primary diagonal sum is:"+primary_diagonal_sum);
        System.out.println("Secondary diagonal sum is:"+secondary_diagonal_sum);*/

        //Time Complexity:O(N2)
        //Space Complexity:O(1)

        //------------------->Optimized approach

        int primary_diagonal_sum=0;
        int secondary_diagonal_sum=0;
        int n=mat.length;
        for(int i=0; i<n; i++){
           primary_diagonal_sum=primary_diagonal_sum+mat[i][i];
           secondary_diagonal_sum=secondary_diagonal_sum+mat[i][n-1-i];
        }
        System.out.println("Primary diagonal sum is:"+primary_diagonal_sum);
        System.out.println("Secondary diagonal sum is:"+secondary_diagonal_sum);

        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        diagonalSum(arr);
    }
}
