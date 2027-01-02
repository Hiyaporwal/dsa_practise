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
    // complexity of insertion at head is O(1)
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
    // complexity of insertion at tail is O(1)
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
    // complexity of insertion at particular position is O(n)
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
       // complexity of insertion in middle is O(n)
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
    // complexity of traversal is O(n)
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
    // complexity of size check is O(1)
    public int getSize(){
        return size;
    }
    // empty check
    // complexity of empty check is O(1) 
    public boolean isEmpty(){
        return head == null ;
    }
    // get head 
    // complexity of get head is O(1)
    public int gethead(){
         if(head==null){
            return -1 ;
         }
         else {
            return head.data ;
         }
    }
    // get tail 
    // complexity of get tail is O(1)
    public int getTail(){
        if(tail==null){
            return -1 ;
        }
        else {
            return tail.data ;
        }
    }
    // clear list
    // complexity of clear list is O(1)
    public void clearList(){
        head = null ;
        tail = null ;
        size = 0 ;
    }
    // search for an element
    // complexity of search is O(n)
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
    // complexity of search position is O(n)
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
    // updation (update using position)
    // complexity of updation is O(n)
    public void updation(int position , int newData){
        if(position<1 || position>size){
            System.out.println("Updation not possible at position " + position);
            return ;
        }
        else {
            Node temp = head ;
            for(int i = 1 ; i<=position-1 ; i++){
                temp = temp.next ;
            }
            temp.data = newData ;

        }
    }
     //change from oldvalue to new value

    public boolean updatevalue(int oldvalue , int newvalue){
        Node temp = head ;
        while(temp!=null){
            if(temp.data == oldvalue){
                temp.data = newvalue ;
                return true ;

            }
            else {
                temp = temp.next ;
            }
        }
        return false ;
    }
    // deletion
    // delete at head
    // complexity of deletion at head is O(1)
    public void deleteAtHead() {
    if (head == null) {
        System.out.println("List is empty. Deletion not possible");
        return;
    } else {
        head = head.next;
        size--;
        if (head == null) {
            tail = null;
        }
    }
}
// delete at tail
public void deleteAttail(){
    if(head == null){
        System.out.println("list is empty");
    }
    if(head == tail){
        head = null ;
        tail = null ;
        size = 0 ; 
        return ;
    }
    Node temp = head ;
    for(int i =1 ; i<=size-2 ; i++){
        temp = temp.next ;
    }
    temp.next = null ;
    tail = temp ;
    size-- ;

}
public void deleteAtposition(int position){
    if(position<1 || position>size){
        System.out.println("Deletion not possible at position " + position);
        return ;
    }
    if(position == 1){
        deleteAtHead();
        return ;
    }
    if(position == size){
        deleteAttail();
        return ;
    }
    // variable setup prev , curr , forward 
    Node prev= head ;
    // prev ko position-2 tak le jao to main nodetodelete ki piche wali node pr pahuch jauga
    for(int i = 1 ; i<=position-2 ; i++){
        prev = prev.next ;
    }
    Node curr = prev.next ;
    Node forward = curr.next ;
    prev.next = forward ;
    curr.next = null ;
    size-- ;


}
// delete by value
public boolean deleteByvalue(int target){
   if(head == null){
    System.out.println("deletion not possible list is empty");
    return false ;
   }
   if(head.data == target){
    deleteAtHead();
        return true ;
   }
   Node prev = head;
   Node curr = head.next ;
   while(curr!=null){
    if(curr.data == target){
        Node forward = curr.next ;
        prev.next = forward ;
        curr.next = null ;
        if(curr == tail){
            tail = prev ;
        }
        size-- ;
        return true ;

    }else {
        prev = curr ;
        curr = curr.next ;

    }
   }
   return false ;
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
        mylist.updation(3, 60 );
        mylist.printList();
        System.out.println("update or not:"+ mylist.updatevalue(500, 1000));
        mylist.printList();
        mylist.deleteAtHead();
        mylist.printList();
        mylist.deleteAttail();
        mylist.printList();
        mylist.deleteAtposition(3);
        mylist.printList();
        mylist.deleteByvalue(1000);
        mylist.printList();


    }

}