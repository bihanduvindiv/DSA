// Submission 3 - Stack made with a linked list
// A stack follows LIFO: last in, first out.
public class LinkedListStack {
    private static class Node {
        int data;
        Node next;

        Node(int value) {
            data = value;
        }
    }

    private Node top;

    // Add a value to the top.
    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    // Remove the top value. Return -1 if the stack is empty.
    public int pop() {
        if (top == null) {
            return -1;
        }
        int value = top.data;
        top = top.next;
        return value;
    }

    // Look at the top value without removing it.
    public int peek() {
        if (isEmpty()) {
            return -1;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void printStack() {
        System.out.print("Top -> ");
        Node current = top;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        LinkedListStack stack = new LinkedListStack();
        stack.push(5);
        stack.push(10);
        stack.push(15);

        stack.printStack();
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        stack.printStack();
    }
}
