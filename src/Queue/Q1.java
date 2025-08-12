package Queue;
class Queue{
    int arr[];
    int size;
    int front;
    int rear;
    public Queue(int n){
        size=n;
        arr=new int[size];
        front=-1;
        rear=-1;
    }

    //----->isEmpty()
    public boolean isEmpty(){
        return rear==-1 && front==-1;
        //TC:O(1)
    }

    //---->add()
    public void add(int data){
        if(front==-1){
            front=0;
        }
        if(rear==size-1){
            System.out.println("Queue is full");
            return;
        }
        rear=rear+1;
        arr[rear]=data;
        //TC:O(1)
    }
    //--->remove()
    public int remove(){
        if(front==-1){
            System.out.println("Queue is empty");
            return Integer.MIN_VALUE;
        }
        int del=arr[front];
        if(front==rear){
            front=rear=-1;
        }else {
            for (int i = 0; i < rear; i++) {
                arr[i] = arr[i + 1];
            }
            rear=rear-1;
        }
        return del;
        //TC:O(N)
    }
    //----->peek()
    public int peek(){
        if(isEmpty()){
            System.out.println("Queue is empty");
        }
        return arr[front];
        //TC:O(1)
    }
}
public class Q1 {
    public static void main(String[] args) {
       Queue q=new Queue(5);
       q.add(1);
       q.add(2);
       q.add(3);
       q.add(4);
       q.add(5);
       while (!q.isEmpty()){
           System.out.println(q.peek());
           int ans=q.remove();
           System.out.println("Removed:"+ans);
       }
    }
}