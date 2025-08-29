class Stackadd2{
    private final int[] stack;
    private int top;
    private final  int size;

    public Stackadd2(int dataSize) {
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
    Stackadd2 s1 = new Stackadd2(3);
    Stackadd2 s2 = new Stackadd2(5);
    Stackadd2 temp = new Stackadd2(8);
    //Stackadd2 output = new Stackadd2(8);

    s1.push(2);
    s1.push(4);
    s1.push(6);

    s2.push(1);
    s2.push(3);
    s2.push(5);
    s2.push(7);
    s2.push(9);



    while (!s2.isEmpty() || !s1.isEmpty()) {
        int val1 = s1.isEmpty() ? Integer.MIN_VALUE : s1.peek();
        int val2 = s2.isEmpty() ? Integer.MIN_VALUE : s2.peek();

        if (val2 >= val1) {
            if (!s2.isEmpty()) {
                temp.push(s2.pop());
            } else {
                temp.push(s1.pop());
            }
        } else {
             temp.push(s1.pop());
        }
    }
    temp.display();

    // Transfer elements from temp to output stack in ascending order
    // while (!temp.isEmpty()) {
    //     output.push(temp.pop());
    // }

    // // Display the output stack
    // output.display();
    }
}

    // while (!s2.isEmpty() || !s1.isEmpty()) {
    //     if (!s2.isEmpty()) {
    //         temp.push(s2.pop());
    //     }
    //     if (!s1.isEmpty()) {
    //         temp.push(s1.pop());
    //     }
    // }
         
    // while (!s2.isEmpty() || !s1.isEmpty()) {
    //     int b1 = s1.pop();
    //     int b2 = s2.isEmpty()? Integer.MIN_VALUE : s2.pop();
    //     if(!s1.isEmpty())
    //    temp.push(b2 > b1 ? b2 : b1);
    //     else if(s1.isEmpty())
    //         temp.push(b1);
    //     else
    //         temp.push(b2);
        
    // }

    // Reverse the order
//     while (!temp.isEmpty()) {
//         output.push(temp.pop());
// }
               //temp.display();
    