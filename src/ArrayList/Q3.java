package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class Q3 {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(3);
        list.add(4);
        list.add(9);
        list.add(6);
        list.add(7);

        //---------->Brute force approach

        /* Collections.sort(list);
        System.out.println(list.get(list.size()-1));*/

        //Time Complexity:O(NlogN)
        //Space Complexity:O(1)

        //--------->Optimized approach

        int largest=list.get(0);
        for(int i=0; i<list.size(); i++){
            largest=Math.max(largest,list.get(i));
        }
        System.out.println(largest);

        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
}
