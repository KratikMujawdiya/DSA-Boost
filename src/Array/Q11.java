package Array;

public class Q11 {
    public static int findPairs(int arr[]){

        //------------->Brute force approach

        /* int count=0;
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                System.out.print("("+arr[i]+","+arr[j]+")"+" ");
                count++;
            }
            System.out.println();
        }
        return count; */

        //when i=0 inner loop n-1 times, i=2 IL=n-2 times, i=n-2 IL=1 times

        //Time Complexity:(n-1)+(n-2)+(n-3)+.....+1=(n-1)(n-1+1)/2=n*(n-1)/2=O(n2)
        //Space complexity=O(1)

        //------------->Optimized approach

        int n=arr.length;
        return n*(n-1)/2;
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        int ans=findPairs(arr);
        System.out.println("Total pairs:"+ans);
    }
}
