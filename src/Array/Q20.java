package Array;

public class Q20 {
    public static int longestSubArr(int arr[],int k){

        //-------------->Brute force approach

        /* int maxLength=0;
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr.length; j++){
                long sum=0;
                int length=0;
                for(int x=i; x<=j; x++){
                    sum=sum+arr[x];
                    length++;
                }
                if(sum==k){
                  maxLength=Math.max(maxLength,length);
                }
            }
        }
        return maxLength;*/

        //Time Complexity:O(n3)
        //Space Complexity:O(1)

        //-------------->Optimized approach

        int maxLength=0;
        for(int i=0; i<arr.length; i++){
            long sum=0;
            for(int j=0; j<arr.length; j++){
               sum=sum+arr[j];
               if(sum==k){
                   maxLength=Math.max(maxLength,j-i+1);
               }
            }
        }
        return maxLength;

        //Time Complexity:O(n2)
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        int arr[]={-1,1,1};
        int k=1;
        int ans=longestSubArr(arr,k);
        System.out.println(ans);
    }
}
