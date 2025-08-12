package String;

public class Q4_1 {
    public static String largeString(String arr[]){

        //----------------->Brute force approach

        /* Arrays.sort(arr);
        return arr[arr.length-1];*/

        //Time Complexity:O(NlogN)
        //Space Complexity:O(1)

        //---------------->Optimized approach

        String s=arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i].compareTo(s)>0){
               s=arr[i];
            }
        }
        return s;
        //Time Complexity:O(N*M) compareTo() takes O(M) tc in worst case when string is too large
        //Space Complexity:O(1)
    }
    public static void main(String[] args) {
        String arr[]={"apple","banana","mango"};
        String ans=largeString(arr);
        System.out.println(ans);
    }
}
