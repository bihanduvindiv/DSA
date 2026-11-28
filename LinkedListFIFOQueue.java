// Submission 3 - FIFO queue made with a linked list
// FIFO means first in, first out.
public class LinkedListFIFOQueue {
    private static class Node {
        int data;
        Node next;

        Node(int value) {
            data = value;
        }
    }

    private Node front;
    private Node rear;

    // Add a value at the rear.
    public void enqueue(int value) {
        Node newNode = new Node(value);
        if (rear == null) {
            front = newNode;
        } else {
            rear.next = newNode;
        }
        rear = newNode;
    }

    // Remove the front value. Return -1 if the queue is empty.
    public int dequeue() {
        if (front == null) {
            return -1;
        }
        int value = front.data;
        front = front.next;
        if (front == null) {
            // Both ends are empty after removing the last node.
            rear = null;
        }
        return value;
    }

    // Look at the front value without removing it.
    public int peek() {
        if (isEmpty()) {
            return -1;
        }
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void printQueue() {
        System.out.print("Front -> ");
        Node current = front;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println("<- Rear");
    }

    public static void main(String[] args) {
        LinkedListFIFOQueue queue = new LinkedListFIFOQueue();
        queue.enqueue(100);
        queue.enqueue(200);
        queue.enqueue(300);

        queue.printQueue();
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Next value: " + queue.peek());
        queue.printQueue();
    }
}
