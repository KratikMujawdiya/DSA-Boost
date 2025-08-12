package TwoDArray;
import java.util.List;
import java.util.ArrayList;
public class Q7 {
    public static List<Integer> spiralOrder(int[][] matrix) {
        int left=0;
        int right= matrix[0].length-1;
        int top=0;
        int bottom=matrix.length-1;
        int count=0;

        int n=matrix.length*matrix[0].length;

        List<Integer>list=new ArrayList<>();

        while (count<n){
            for(int i=left; i<=right&&count<n; i++){
                list.add(matrix[top][i]);
                count++;
            }
            top++;
            for(int i=top; i<=bottom&&count<n; i++){
                list.add(matrix[i][right]);
                count++;
            }
            right--;
            for(int i=right; i>=left&&count<n; i--){
                list.add(matrix[bottom][i]);
                count++;
            }
            bottom--;
            for(int i=bottom; i>=top&&count<n; i--){
                list.add(matrix[i][left]);
                count++;
            }
            left++;
        }
        return list;
    }
    public static void main(String[] args) {
        int matrix[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        List<Integer>ans=spiralOrder(matrix);
        System.out.println(ans);
    }
}
