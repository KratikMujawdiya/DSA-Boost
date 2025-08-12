package ArrayList;

import java.util.ArrayList;

public class Q6 {
    public static void main(String[] args) {
        ArrayList<Integer>list1=new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        ArrayList<Integer>list2=new ArrayList<>();
        list2.add(4);
        list2.add(5);
        list2.add(6);
        ArrayList<Integer>list3=new ArrayList<>();
        list3.add(7);
        list3.add(8);
        list3.add(9);

        ArrayList<ArrayList<Integer>>ans=new ArrayList<>();
        ans.add(list1);
        ans.add(list2);
        ans.add(list3);

        System.out.println(ans);
    }
}
