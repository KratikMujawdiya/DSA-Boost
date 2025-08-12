package LinkedList;

public class Q13 {
    public class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head;
    public Node addTwoList(Node l1,Node l2){
        Node temp1=l1;
        Node temp2=l2;
        Node ans=new Node(-1);
        Node temp=ans;
        int sum,carry=0;
        while (temp1!=null||temp2!=null){
            sum=carry;
            if(temp1!=null){
                sum=sum+temp1.data;
                temp1=temp1.next;
            }
            if(temp2!=null){
                sum=sum+temp2.data;
                temp2=temp2.next;
            }
            temp.next=new Node(sum%10);
            temp=temp.next;
            carry=sum/10;
        }
        if(carry!=0){
            temp.next=new Node(carry);
        }
        return ans.next;
    }
    public static void main(String[] args) {
        Q13 l1=new Q13();
        l1.head=l1.new Node(2);
        l1.head.next=l1.new Node(4);
        l1.head.next.next=l1.new Node(3);

        Q13 l2=new Q13();
        l2.head=l2.new Node(5);
        l2.head.next=l2.new Node(6);
        l2.head.next.next=l2.new Node(4);

        //l1+l2=7->0->8

       Node addList=l1.addTwoList(l1.head,l2.head);
       Node currNode=addList;
       while (currNode!=null){
           System.out.print(currNode.data+"->");
           currNode=currNode.next;
       }
        System.out.println("null");
    }
}
