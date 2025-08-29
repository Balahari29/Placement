public class Que{
    private final  int[] queue;
    private final int maxsize;
    private int rear,front;
    public Que(int size){
        maxsize =size;
        queue = new int[maxsize];
        rear =-1;
        front =-1;
    }
    public boolean isFull(){
        return rear == maxsize-1;
    }
    public boolean isEmpty(){
        return front ==-1 && rear ==-1;
    }
    public void enqueue(int data){
        if(isFull()){
         System.out.println("Queue is full");
         return;
        }
        if(front==-1){
            front=0;
        }
        queue[++rear] =data;
    }
    public int dequeue(){
        int value = queue[front];
        if(isEmpty()){
            System.out.println("Queue is empty ");
           return -1;
        }
        if(front==rear){
            front =-1;
            rear =-1;
        }
        else{
            front++;
        }
       return value;

    }
    public int poll(){
        return dequeue();
    }
    public int element(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        return queue[front];
    }
  
    public void display(){
        if(isEmpty()){
            System.out.print("Queue is Empty");
            return;
        }
        for(int i=front;i<=rear; i++){
            System.out.print( queue[i]+" ");
        }
    }
}