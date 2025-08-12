package TwoDArray;

public class Q3 {
    public static int printMax(int matrix[][]){
        int max=Integer.MIN_VALUE;
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(max<matrix[i][j]){
                    max=matrix[i][j];
                }
            }
        }
        return max;
        //Time Complexity:O(N2)
        //Space Complexity:O(1)
    }
    public static int printMin(int matrix[][]){
        int min=Integer.MAX_VALUE;
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(min>matrix[i][j]){
                    min=matrix[i][j];
                }
            }
        }
        return min;
        //Time Complexity:O(N2)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int matrix[][]={{2,3,4,5},{4,7,8,10},{13,12,11,1}};
        int ans1=printMax(matrix);
        System.out.println("Maximum is:"+ans1);
        int ans2=printMin(matrix);
        System.out.println("Minimum is:"+ans2);
    }
}
