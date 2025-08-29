public class QueStr {
     private String[] Queue;
    private int front,rear;
    private int maxSize;

    QueStr(int size){
        Queue =new String[size];
        front=-1;
        rear=-1;
        maxSize=size;
    }
//--------------------------------//
    public void enqueue(String data){
        if(isFull()){
            System.out.println("Queue is Full");
            return;
        }
        if(front==-1){
            front =0;
        }
        Queue[++rear]=data;
    }
//--------------------------------//
    public String dequeue(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return null;
        }
        String value=Queue[front];
        if(front==rear){
            front=-1;
            rear=-1;
        }else{
            front++;
        }
        return value;
    }
//--------------------------------//
    public void display(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return;
        }
        for(int i=front;i<=rear;i++){
            System.out.print(Queue[i]+" ");
        }
    }
//--------------------------------//
    public String poll(){
        return dequeue();
    }

    public String element(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return null;
        }
        return Queue[front];
    }
    public int size(){
        return rear-front;
    }
//--------------------------------//
    public boolean isFull(){
        return rear==maxSize-1;
    }
//--------------------------------//
    public boolean isEmpty(){
        return front==-1 && rear==-1;
    }
}
