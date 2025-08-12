package TwoDArray;

public class Q1 {
    public static void printRowWise(int nums[][]){
        System.out.println("Row_Wise Printing:-");
        for(int i=0; i<nums.length; i++){
            for(int j=0; j<nums.length; j++){
                System.out.print(nums[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void printColumnWise(int nums[][]){
        System.out.println("Column_Wise Printing:-");
        for(int i=0; i<nums.length; i++){
            for(int j=0; j<nums.length; j++){
                System.out.print(nums[j][i]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
        printRowWise(arr);
        //Time Complexity:O(N2)
        //Space Complexity:O(1)
        printColumnWise(arr);
        //Time Complexity:O(N2)
        //Space Complexity:O(1)
    }
}
