package ArrayList;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class Q10 {
    public static void main(String[] args) {
        //create
        List<Integer>l=new ArrayList<>();

        //println()
        System.out.println(l);

        //add()
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        l.add(5);

        //add(index,element)
        l.add(2,2);
        l.add(5,6);
        System.out.println(l);

        //addAll(index,collection)
        List<Integer>l1=new ArrayList<>();
        l1.add(11);
        l1.add(12);
        l1.add(13);
        l1.addAll(3,l);
        System.out.println(l1);

        //size()
        System.out.println(l.size());

        //get()
        for(int i=0; i<l.size(); i++){
            System.out.print(l.get(i)+" ");
        }
        System.out.println();

        //remove()
        l.remove(l.size()-1);
        System.out.println(l);

        //removeAll(index,collection)
        l1.removeAll(l);
        System.out.println(l1);

        //contains()
        System.out.println(l.contains(5));

        //equals()
        System.out.println(l.equals(l1));

        //indexOf()
        System.out.println(l.indexOf(2));

        //lastIndexOf()
        System.out.println(l.lastIndexOf(2));

        //set()
        l.set(5,5);
        System.out.println(l);

        //isEmpty()
        System.out.println(l.isEmpty());

        //toArray()
        System.out.println(l.toArray());
        System.out.println(Arrays.toString(l.toArray()));

        //toString()
        String s=l.toString();
        System.out.println(s);

        //clear()
        l1.clear();
        System.out.println(l1);
    }
}
