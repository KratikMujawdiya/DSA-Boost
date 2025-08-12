package Stack;
//import
import java.util.Stack;
public class Q5 {
    public static void main(String[] args) {

        //---------------------->Stack using Collection framework

        //create
        Stack<Integer>s=new Stack<>();

        //push()
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);

        //print()
        System.out.println(s);

        //pop()
        System.out.println(s.pop());
        System.out.println(s);

        //peek()
        System.out.println(s.peek());

        //isEmpty()
        System.out.println(s.isEmpty());

        //search()
        System.out.println(s.search(1));//last se kitne number pe aata hai

        //contains()
        System.out.println(s.contains(2));

        //size()
        System.out.println(s.size());

        //indexOf()
        System.out.println(s.indexOf(3));

        //lastIndexOf()
        System.out.println(s.lastIndexOf(1));

        //lastElement()
        System.out.println(s.lastElement());

        //add() and add(index,element)
        s.add(5);
        s.add(1,-1);
        System.out.println(s);

        //remove()
        System.out.println(s.remove(s.size()-1));

        //elementAt()
        System.out.println(s.elementAt(0));

        //set()
        s.set(1,1);
        System.out.println(s);

        //toArray()
        System.out.println(s.toArray());
        //toString()
        System.out.println(s.toString());

         s.clear();
        System.out.println(s);
    }
}
