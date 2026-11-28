// Submission 3 - Circular Doubly Linked List
public class CircularDoublyLinkedList {
    // A node has a link in both directions.
    private static class Node {
        int data;
        Node next;
        Node previous;

        Node(int value) {
            data = value;
        }
    }

    private Node head;
    private int size;

    // Add a value at the end of the list.
    public void addLast(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            // With one node, both links point to itself.
            head = newNode;
            newNode.next = newNode;
            newNode.previous = newNode;
        } else {
            Node tail = head.previous;
            // Put the new node between the old tail and the head.
            newNode.previous = tail;
            newNode.next = head;
            tail.next = newNode;
            head.previous = newNode;
        }
        size++;
    }

    public boolean isEmpty() {
        return head == null;
    }

    // Remove the first value. Return -1 if the list is empty.
    public int removeFirst() {
        if (head == null) {
            return -1;
        }

        int removedValue = head.data;
        if (head.next == head) {
            head = null;
        } else {
            Node tail = head.previous;
            head = head.next;
            // Join the tail to the new head to close the circle.
            tail.next = head;
            head.previous = tail;
        }
        size--;
        return removedValue;
    }

    public void printForward() {
        System.out.print("Forward: ");
        Node current = head;
        // Stop after visiting each node once.
        for (int i = 0; i < size; i++) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public void printBackward() {
        System.out.print("Backward: ");
        if (isEmpty()) {
            System.out.println();
            return;
        }

        // Start at the tail and follow the previous links.
        Node current = head.previous;
        for (int i = 0; i < size; i++) {
            System.out.print(current.data + " ");
            current = current.previous;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.printForward();
        list.printBackward();
        System.out.println("Removed first value: " + list.removeFirst());
        list.printForward();
    }
}
