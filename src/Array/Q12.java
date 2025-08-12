package Array;

public class Q12 {
    public static boolean isSorted(int arr[]){

        //----------------->Brute force approach

        /* for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[j]<arr[i]){
                    return false;
                }
            }
        }
        return true; */

        //Time Complexity=O(n2)
        //Space Complexity=O(1)

        //----------------->Optimized approach

        for(int i=1; i<arr.length; i++){
            if(arr[i]<arr[i-1]){
                return false;
            }
        }
        return true;

        //Time Complexity=O(n)
        //Space Complexity=O(1)
    }
    public static void main(String[] args) {
        int arr[]={1,2,2,3,3,4};
        boolean ans=isSorted(arr);
        System.out.println(ans);
    }
}
