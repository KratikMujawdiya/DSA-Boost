package Searching;

public class Q15 {
    public static boolean searchMatrix(int matrix[][],int target){

        //--------------->Brute force approach

        /*for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j]==target){
                    return true;
                }
            }
        }
        return false;*/

        //Time Complexity:O(N)
        //Space Complexity:O(1)

        //------------------>Optimized approach

        int rows=matrix.length,cols=matrix[0].length;
        if(rows==1 && cols==1){
            return matrix[0][0]==target;
        }
        int s=0,e=rows*cols-1;
        while (s<=e){
            int mid=s+(e-s)/2;
            int rowIndex=mid/cols;
            int colIndex=mid%cols;
            if(matrix[rowIndex][colIndex]==target){
                return true;
            }
            else if(matrix[rowIndex][colIndex]>target){
                e=mid-1;
            }else{
                s=mid+1;
            }
        }
        return false;

        //Time Complexity:O(logN)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int matrix[][] = {{1,3,5,7},{10,11,16,20},{23,30,34,60}}, target = 34;
        boolean ans=searchMatrix(matrix,target);
        System.out.println(ans);
    }
}
