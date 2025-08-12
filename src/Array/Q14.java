package Array;

import java.util.ArrayList;
import java.util.Arrays;

public class Q14 {
    public static int[] findUnion(int arr1[],int arr2[]){

        //------------------>Brute force approach

        /* HashSet<Integer>set=new HashSet<>();
        for(int i:arr1){
            set.add(i);
        }
        for(int i:arr2){
            set.add(i);
        }
        int ans[]=new int[set.size()];
        int j=0;
        for(int i:set){
            ans[j++]=i;
        }
        return ans; */

        //Time Complexity:O(n1logn+n2logn)+O(n1+n2)
        //Space Complexity:O(n1+n2)(for HashSet in worst case)+O(n1+n2)(for return the ans by ans array)

        //----------------->Optimize approach(Like Merge function from Merge sort)

        int n=arr1.length,m=arr2.length;
        ArrayList<Integer>union=new ArrayList<>();
        int i=0,j=0;
        while (i<n && j<m){
            if(arr1[i]<=arr2[j]){
                if(union.size()==0||union.get(union.size()-1)!=arr1[i]){
                    union.add(arr1[i]);
                }
                i++;
            }else{
                if(union.size()==0||union.get(union.size()-1)!=arr2[j]){
                    union.add(arr2[j]);
                }
                j++;
            }
        }
        while (i<n){
            if(union.get(union.size()-1)!=arr1[i]){
                union.add(arr1[i]);
            }
            i++;
        }
        while (j<m){
            if(union.get(union.size()-1)!=arr2[j]){
                union.add(arr2[j]);
            }
            j++;
        }
        int arr[]=new int[union.size()];
        int x=0;
        for(int k:union){
           arr[x++]=k;
        }
        return arr;

        /* Time Complexity: O(m+n), Because at max i runs for n times and j runs for m times.
         When there are no common elements in arr1 and arr2 and all elements in arr1, arr2 are
          distinct.
        Space Complexity : O(m+n) {If Space of Union ArrayList is considered}
        O(1) {If Space of union ArrayList is not considered}*/
    }
    public static void main(String[] args) {
        int arr1[] = {1,2,3,4,5,6,7,8,9,10};
        int arr2[] = {2,3,4,4,5,11,12};
        int union[]=findUnion(arr1,arr2);
        System.out.println(Arrays.toString(union));
    }
}
