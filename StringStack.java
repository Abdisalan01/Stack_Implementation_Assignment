// StringStack.java
// This class defines the Stack structure using a String array.

public class StringStack {

    private String[] stackArray;  // Array to store stack items
    private int top;              // Index of top element
    private int size;             // Stack capacity

    // Constructor
    public StringStack(int size) {
        this.size = size;
        stackArray = new String[size];
        top = -1;
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Check if stack is full
    public boolean isFull() {
        return top == size - 1;
    }

    // Push method
    public void push(String value) {
        if (isFull()) {
            System.out.println("Stack is full! Cannot push: " + value);
        } else {
            top++;
            stackArray[top] = value;
            System.out.println("Pushed: " + value);
        }
    }

    // Pop method
    public String pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty! Nothing to pop.");
            return null;
        } else {
            String value = stackArray[top];
            stackArray[top] = null;
            top--;
            System.out.println("Popped: " + value);
            return value;
        }
    }

    // Peek method
    public String peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty! No top element.");
            return null;
        } else {
            return stackArray[top];
        }
    }

    // Display stack elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Stack elements (top to bottom):");
            for (int i = top; i >= 0; i--) {
                System.out.println(stackArray[i]);
            }
        }
    }
}
