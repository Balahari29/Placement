public class LinkedListExp {
    private Node head;

    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }
    public void addMid(int data,int index){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
                return;
        }
        Node current = head;
        for(int i=0;i<index-1;i++){
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;

    }
    public void removeMid(int index){
        if(head == null){
            System.out.println("list is Empty");
            return;
        }
        Node current =head;
        for(int i=0;i<index-1;i++){
            current = current.next;
        }
        current.next = current.next.next;
    }
    public void sum(){
        Node current = head;
        int sum = 0;
        while(current!= null){
            sum += current.data;
            current = current.next;
        }
        System.out.println("Sum of elements is: "+sum);

    }

    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
    public void addLast(int data){
        add(data);
    }
    public void removelast() {//1 2 3 4 
        Node previous = head;
        if(previous.next== null){
            head = null;
        }
        else{
        while(previous.next.next != null){
              previous = previous.next;
        }
        previous.next= null;
    }
        
    }
    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null) head = newNode;
        else{
        newNode.next =head;
        head = newNode; 
    }
}
    public void removefirst(){
        
        Node current = head.next;
        head = null;
        head = current;
    }
    public void index(int data){
         
        }
    }
    
