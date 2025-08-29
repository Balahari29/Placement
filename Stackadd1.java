class Stackadd1{
    private final int[] stack;
    private int top;
    private final  int size;

    public Stackadd1(int dataSize) {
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
        
    }

    public int pop() {
        if (isEmpty()) {
             System.out.println("Stack is empty");
             return -1;
        } 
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
        for (int i = top; i >= 0; i--) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Stack s1 = new Stack(5);
        Stack s2 = new Stack(5);
         Stack temp = new Stack(10);
         Stack temp2 = new Stack(10);
        Stack output = new Stack(10);
        s1.push(2);
        s1.push(4);
        s1.push(6);
        s1.push(8);
        s1.push(10);
        
        s2.push(1);
        s2.push(3);
        s2.push(5);
        s2.push(7);
        s2.push(9);
        
            while(!s1.isEmpty() && !s2.isEmpty()) {

                int b1 = s1.pop();
                output.push(b1);
                temp2.push(b1);
                int b2 = s2.pop();
                output.push(b2);
                temp2.push(b2);
            }

            while(!temp2.isEmpty()) {
                temp.push(temp2.pop());
            }
             output.display();
            temp.display();
           

        }
    }
