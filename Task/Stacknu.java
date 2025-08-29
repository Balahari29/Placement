public class Stacknu {
	 private final int[] stack;
    private int top;
    private int size;

    public Stacknu(int dataSize) {
        stack = new int[dataSize];
        top = -1;
        size = dataSize;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == size - 1;
    }

    public void push(int value) {
        if (isFull()) {
            System.out.println("Stack is full");
            return;
        } 
            stack[++top] = value;
            size++;
        
    }

    public int pop() {
        if (isEmpty()) {
             System.out.println("Stack is empty");
             return -1;
        } 
        size--;
        return stack[top--];
    }

    public int peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            System.out.println("Stack is empty");
            return top;
        }
    }
    public void display() {
        if(isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        for (int i = top; i >=0; i--) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }
   
}