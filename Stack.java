class Stack {
    private  int[] stack;
    private int top;
    private  int size;

    public Stack() {
         size = 10;
        stack = new int[size];
        top = -1;
       
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == size - 1;
    }

    public void push(int value) {
        if (isFull()) {
           resize();
        } 
            stack[++top] = value;
    
        
    }

    public int pop() {
        if (isEmpty()) {
             System.out.println("Stack is empty");
             return -1;
        } 
        
        return stack[top--];
    }
     private void resize() {
        int newCapacity = size * 2;
        int[] newStack = new int[newCapacity];
        
    
        for (int i = 0; i <= top; i++) {
            newStack[i] = stack[i];
        }
        
        stack = newStack;
        size = newCapacity;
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
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        s.push(60);
        s.push(70);
        s.push(80);
        s.push(90);
        s.push(100);
        s.push(110);
        s.push(765);
        s.pop();
        System.out.println("Top element is: " + s.peek());
        s.display();
    }
}