package Array;

public class Q6 {
    public static int findSecondSmall(int arr[]){

        //------------>Brute force approach(It works when duplicates are not present)

        /*
          if(arr.length<2){
             return -1;
          }
         Arrays.sort(arr);
         return arr[1]; */

        //Time Complexity: O(N*log(N))
        //Space Complexity: O(1)

        //---------------->Brute force approach-2

        /* int small=Integer.MAX_VALUE, secondSmall=Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
           small=Math.min(small,arr[i]);
        }
        for(int i=0; i<arr.length; i++){
           if(secondSmall>arr[i] && arr[i]!=small){
               secondSmall=arr[i];
           }
        }
        return secondSmall; */

        //Time Complexity: O(N)
        //Space Complexity: O(1)

        //----------->Optimized approach

        int small=Integer.MAX_VALUE, secondSmall=Integer.MAX_VALUE;

        for(int i=0; i<arr.length; i++){
            if(small>arr[i]){
                secondSmall=small;
                small=arr[i];
            } else if (secondSmall>arr[i] && arr[i]!=small) {
                secondSmall=arr[i];
            }
        }
        return secondSmall;

        //Time Complexity: O(N)
        //Space Complexity: O(1)
    }
    public static void main(String[] args) {
        int[] arr = {2,2,69,77,145,20};
        int ans=findSecondSmall(arr);
        System.out.println("Second smallest element in a given array is:"+ans);
    }
}
