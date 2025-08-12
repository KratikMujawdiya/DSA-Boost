package ArrayList;
import java.util.ArrayList;
import java.util.Arrays;

public class Q1 {
    public static void main(String[] args) {
       //create
       ArrayList<Integer>list1=new ArrayList<>();
       ArrayList<Integer>list2=new ArrayList<>();

       //add()
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);
        list1.add(5);

        //println()
        System.out.println(list1);

        //add(int index,int element)
        list1.add(0,0);
        System.out.println(list1);

        //addAll(int index, collection<Integer>name)
        list2.add(6);
        list2.add(7);
        list1.addAll(6,list2);
        System.out.println(list1);

        //size()
        System.out.println(list1.size());

        //get()
        for(int i=0; i<list1.size(); i++){
            System.out.print(list1.get(i)+",");
        }
        System.out.println();

        //remove()
        list1.remove(7);
        System.out.println(list1);

        //removeAll(collection )
        list1.removeAll(list2);
        System.out.println(list1);

        //contains()
        System.out.println(list1.contains(12));

        //equals()
        System.out.println(list1.equals(list2));

        //indexOf()
        System.out.println(list1.indexOf(3));

        //lastIndexOf()
        System.out.println(list1.lastIndexOf(0));

        //set()
        list1.set(0,-1);
        System.out.println(list1);

        //isEmpty()
        System.out.println(list1.isEmpty());

        //toArray()
         System.out.println(Arrays.toString(list1.toArray()));

         //toString()
         String s=list1.toString();
         System.out.println(s);

         //clear()
         list2.clear();
         System.out.println(list2);
    }
}
