class Bubblesortusingstack{
private final int[] stack;
    private int top;
    private final  int size;

    public Bubblesortusingstack(int dataSize) {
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
        int n = 5;
        Bubblesortusingstack stack = new Bubblesortusingstack(n);
        Bubblesortusingstack stack1 = new Bubblesortusingstack(n);
       Bubblesortusingstack tempStack = new Bubblesortusingstack(n);
        // Push all elements onto the stack
        stack.push(34);
        stack.push(3);
        stack.push(31);  // 23 98 31 3 34 
        stack.push(98);
        stack.push(23);
       while (!stack.isEmpty()) {
            int a = stack.pop();

            while (!stack1.isEmpty() && stack1.peek() > a) {
                stack.push(stack1.pop());
            }

            stack1.push(a);
            
        }
        while(!stack1.isEmpty()){
                tempStack.push(stack1.pop());
            }

        tempStack.display();

        // for (int i = 0; i < n - 1; i++) {
        //     while (!stack.isEmpty()) {
        //         int curr = stack.pop();
        //         System.out.println("Current: " + curr);
        //         if (curr > stack.peek()) {
        //             tempStack.push(curr);
        //         } else {
        //             stack1.push(curr);
        //         }
        //     }
        //     // if(!tempStack.isEmpty()) {
        //     //     stack1.push(tempStack.pop());
        //     // }
        // }
        
    }
}

