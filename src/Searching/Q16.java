package Searching;

public class Q16 {
    public static boolean searchMatrix(int matrix[][],int target){

        //---------->Brute force approach

        /* for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j]==target){
                    return true;
                }
            }
        }
        return false;*/

        //Time Complexity:O(N)
        //Space Complexity:O(1)

        //----------------->Optimized approach

        //Stair Case Search
        int m=matrix.length,n=matrix[0].length;
        int row=0,col=n-1;
        while(row<=m-1 && col>=0){
            if(matrix[row][col]==target){
                return true;
            }
            else if(matrix[row][col]<target){
                row++;
            }else{
                col--;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int matrix[][]={{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24}};
        int target=5;
        boolean ans=searchMatrix(matrix,target);
        System.out.println(ans);
    }
}
