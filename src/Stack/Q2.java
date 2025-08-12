package Stack;

import java.util.ArrayList;

class Stack3{
    ArrayList<Integer>list=new ArrayList<>();
    //isEmpty()
    public boolean isEmpty(){
        return list.size()==0;
        //Time Complexity:O(1)
        //Space Complexity:O(1)
    }
    //push()
    public void push(int data){
        list.add(data);
        //Time Complexity:O(1)
        //Space Complexity:O(1)
    }
    //pop()
    public int pop(){
        if(isEmpty()){
            return -1;
        }
        int top=list.get(list.size()-1);
        list.remove(list.size()-1);
        return top;
        //Time Complexity:O(1)
        //Space Complexity:O(1)
    }
    //peek()
    public int peek(){
        if(isEmpty()){
            return -1;
        }
       return list.get(list.size()-1);
        //Time Complexity:O(1)
        //Space Complexity:O(1)
    }
}
public class Q2 {
    public static void main(String[] args) {
       Stack3 s=new Stack3();
       s.push(1);
       s.push(2);
       s.push(3);
       while (!s.isEmpty()){
           System.out.println(s.peek());
           s.pop();
       }
    }
}
