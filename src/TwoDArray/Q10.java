package TwoDArray;

public class Q10 {
    public static void stairCaseSearch(int mat[][],int key){

        //-------------->Brute force approach

        /* for(int i=0; i<mat.length; i++){
            for(int j=0; j<mat[0].length; j++){
                if(mat[i][j]==key){
                    System.out.println("("+i+","+j+")");
                }
            }
        }*/

        //Time Complexity:O(N2)
        //Space Complexity:O(1)

        //------------->Optimized approach(StairCase Search)

        int n=mat.length,m=mat[0].length;
        int i=0,j=m-1;
        while(j>=0 && i<=n-1){
            int cellValue=mat[i][j];
            if(cellValue==key){
                break;
            }
            else if(key<cellValue){
                //left move
                j--;
            }else{
                //bottom move
                i++;
            }
        }
        System.out.println(key+" found at index:("+i+","+j+")");

        //Time Complexity:O(N+M)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int mat[][]={{10,20,30,40},{15,25,35,45},{27,29,37,48},{32,33,39,50}};//Sorted
        int key=33;
        stairCaseSearch(mat,key);
    }
}
