package Stack;
class Stack{
    int size=1000;
    int arr[]=new int[size];
    int top=-1;

    //push()
    void push(int val){
       top++;
       arr[top]=val;
       //Time Complexity:O(1)
       //Space Complexity:O(1)
    }
    //pop()
    int pop(){
        int x=arr[top];
        top--;
        return x;
        //Time Complexity:O(1)
        //Space Complexity:O(1)
    }
    //peek()
   int peek(){
        if(top==-1){
            return top;
        }
        return arr[top];
       //Time Complexity:O(1)
       //Space Complexity:O(1)
   }
   //size()
   int size(){
        return top+1;
       //Time Complexity:O(1)
       //Space Complexity:O(1)
   }
}
public class Q1 {
    public static void main(String args[]){
       Stack s=new Stack();
       s.push(1);
       s.push(2);
       s.push(3);
       s.push(4);
       s.push(5);
        System.out.println(s.peek());
        System.out.println(s.pop());
        System.out.println(s.peek());
        System.out.println(s.size());
    }
}
