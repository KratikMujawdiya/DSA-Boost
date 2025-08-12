package ArrayList;

import java.util.ArrayList;

public class Q2 {
    public static void main(String[] args) {
        ArrayList<Integer>list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        //--------------->Brute force approach

        /* ArrayList<Integer>ans=new ArrayList<>();
        for(int i=0; i<list.size(); i++){
            ans.add(list.get(i));
        }
        System.out.println(ans);*/

        //Time Complexity:O(N)
        //Sace Complexity:O(N)

        //--------------->Optimized approach

        int l=0,r=list.size()-1;
        while (l<r){
            int temp=list.get(l);
            list.set(l,list.get(r));
            list.set(r,temp);
            l++;
            r--;
        }
        System.out.println(list);

        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
}
