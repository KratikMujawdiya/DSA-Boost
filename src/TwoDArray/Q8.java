package TwoDArray;

import java.util.ArrayList;

public class Q8 {
    public static void printWave(int mat[][]){
        int left=0;
        int right=mat[0].length-1;
        int top=0;
        int bottom=mat.length-1;

        ArrayList<Integer>list=new ArrayList<>();

        while (left<=right){
            for (int i=top; i<=bottom; i++){
                list.add(mat[i][left]);
            }
            left++;
            for (int i=bottom; i>=top; i--){
                list.add(mat[i][left]);
            }
            left++;
        }

        System.out.println(list);
    }
    public static void main(String[] args) {
        int mat[][] = {{1,2,3,4},
                       {5,6,7,8},
                      {9,10,11,12},
                      {13,14,15,16},
                      {17, 18, 19, 20}};
        printWave(mat);
        //Time Complexity: O(N2)
        //Space Complexity: O(1)
    }
}
