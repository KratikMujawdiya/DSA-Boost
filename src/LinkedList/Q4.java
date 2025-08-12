package LinkedList;

public class Q4 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;

    public int findKey(Node head,int key){

       //-------------->Way-1

      //Base Case
      if(head==null){
          return -1;
      }

      //Work
      if(head.data==key){
          return 0;
      }

      //Recursive call
      int idx=findKey(head.next,key);

      if(idx==-1){
          return -1;
      }

      return idx+1;

      //Time Complexity:O(N)
      //Space Complexity:O(N)
    }
    public int findKey1(Node head,int key){
        int i=0;
        Node currNode=head;
        while (currNode!=null){
            if(currNode.data==key){
                return i;
            }
            currNode=currNode.next;
            i++;
        }
        return -1;
        //Time Complexity:O(N)
        //Space Complexity:O(1)
    }
    public static void main(String args[]){
       Q4 ll=new Q4();
       ll.head=ll.new Node(1);
       ll.head.next=ll.new Node(2);
       ll.head.next.next=ll.new Node(3);
       ll.head.next.next.next=ll.new Node(4);
       int key=3;

       //-------------->Way-1
       int ans=ll.findKey(ll.head,key);
       System.out.println("Key found at index:"+ans);

       //-------------->Way-2
       int ans1=ll.findKey1(ll.head,key);
       System.out.println("Key found at index:"+ans1);
    }
}
