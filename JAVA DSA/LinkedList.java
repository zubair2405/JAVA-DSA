public class LinkedList {
    Node head;
    int size;
    LinkedList(){
        this.size=0;
    }
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
            size++;
        }
    }

        public void addFirst(int data){
            Node newNode=new Node(data);
            if(head==null){
                head=newNode;
                return;
            }
            newNode.next=head;
            head=newNode;
        }
        public void addLast(int data){
            Node newNode=new Node(data);
            if(head==null){
                head=newNode;
                return;
            }
            Node curr=head;
            while(curr.next!=null){
                curr=curr.next;
            }
            curr.next=newNode;
        }
        public void deleteFirst(){
            if(head==null){
                System.out.println("List is Empty");
                return;
            }
            size--;
            head=head.next;
        }
        public void deleteLast(){
            if(head==null){
                System.out.println("List is empty");
                return;
            }
            size--;
            if(head.next==null){
                head=null;
                return;
            }
            
            Node secondLast=head;
            Node lastNode=head.next;
            while(lastNode.next!=null){
                lastNode=lastNode.next;
                secondLast=secondLast.next;
            }
            secondLast.next=null;
        }
        public int getSize(){
            return size;
        }
        public void printList(){
            Node curr=head;
            while(curr!=null){
                System.out.print(curr.data+"->");
                curr=curr.next;
            }
            System.out.println("null");
        }
    public static void main(String[] args) {
        LinkedList LL=new LinkedList();
        LL.addFirst(10);
        LL.addLast(20);
        LL.addLast(30);
        LL.addLast(40);
        LL.printList();
        System.out.println("after del last node");
        LL.deleteLast();
        LL.printList();
        System.err.println("after del first node");
        LL.deleteFirst();
        LL.printList();
        System.err.println("Linked List size is: "+LL.getSize());
    }
}
