public class Singlylinkedlist{
    static class Node{
        int data ;
        Node next ;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    private Node head ;
    private Node tail;
    private int size ;
    // constructor
    public void  SinglyLinkedList(){
        this.head = null;
        this.tail = null;
        this.size = 0 ;

    }
    // Insertion 
    //Insertion at beginning(insert at head)
    public void insertAtHead(int data){
        Node newNode = new Node(data);
        if(head ==null && tail==null){
            head = newNode;
            tail = newNode ;
        }
        else {
            newNode.next = head ;
            head = newNode ;
        }
        // 
        size ++ ;
    }
    // Insertion at end (insert at tail)
    public void inserAtTail(int data){
        Node newNode = new Node(data);
        if(head ==null && tail==null){
            head = newNode;
            tail = newNode;
        }
        else {
            tail.next = newNode;
            tail = newNode;
        }
        size ++ ;

    } 
    // insert at particular postion
    public void insertAtPosition(int position, int data){
       if(position <1  || position > size+1){
        // insertion not possible
        System.out.println("Insertion not possible at position " + position);
        return ;

       }
       if(position == 1){
        insertAtHead(data);
        return ;
       }
       if(position == size + 1){
        inserAtTail(data);
        return ;
       }
       // insert in middle 
       Node prevNode = head ;
       // move prevNode by (postion-2 )steps to reach prevNode 
       for(int i = 1 ; i<=position-2 ; i++){
        prevNode = prevNode.next;
       }
       Node newNode = new Node(data);
       newNode.next = prevNode.next;
       prevNode.next = newNode ;
       size ++ ;


    }
    // traversal 
    public void printList(){
        Node temp = head ;
        while(temp!=null){
            System.out.print(temp.data + " -> ");
            temp = temp.next ;
        }
        System.out.println();
    }
    // utility function 
    // size check 
    public int getSize(){
        return size;
    }
    // empty check 
    public boolean isEmpty(){
        return head == null ;
    }
    // get head 
    public int gethead(){
         if(head==null){
            return -1 ;
         }
         else {
            return head.data ;
         }
    }
    // get tail 
    public int getTail(){
        if(tail==null){
            return -1 ;
        }
        else {
            return tail.data ;
        }
    }
    // clear list
    public void clearList(){
        head = null ;
        tail = null ;
        size = 0 ;
    }
    // search for an element
    public boolean search(int target){
        Node temp = head ;
        while(temp!=null){
            if(temp.data == target){
                return true ;
            }
            temp = temp.next ;
        }
        return false ;
    }
    // return postion of target
    public int searchPosition(int target){
        Node temp = head ;
        int position = 1 ;
        while(temp!=null){
            if(temp.data == target){
                return position ;
            }
            temp = temp.next ;
            position ++ ;
        }
        return -1 ;
    }





    public static void main(String[] args){
        Singlylinkedlist  mylist = new Singlylinkedlist();
        if(mylist.isEmpty()){
            System.out.println("List is empty");
        }
        else {
            System.out.println("List is not empty");

        }
        System.out.println("Size of list is : " + mylist.getSize());
        mylist.insertAtHead(10);
        mylist.printList();
        mylist.insertAtHead(20);
        mylist.printList(); 
        mylist.insertAtHead(30);
        mylist.printList();

        mylist.inserAtTail(40);
        mylist.printList();

        mylist.inserAtTail(50);
        mylist.printList();

        mylist.insertAtPosition(1,22);
        mylist.printList();

        mylist.insertAtPosition(7,80);
        mylist.printList();

        mylist.insertAtPosition(5,500);
        mylist.printList();

        System.out.println("head of list is : " + mylist.gethead());
        System.out.println("tail of list :"+ mylist.getTail());
        System.out.println("Size of list :"+ mylist.getSize());
        System.out.println("Search for 500: " + mylist.search(500));
        System.out.println("find position of 500 :"+ mylist.searchPosition(500));


    }

}