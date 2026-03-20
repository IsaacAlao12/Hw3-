public class SinglyLinkedList<T> {

    //Node class
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public SinglyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    //Insert At Head
    public void insertAtHead(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;

        if (tail == null) { //first element
            tail = newNode;
        }

        size++;
    }

    //Insert At Tail
    public void insertAtTail(T data) {
        Node<T> newNode = new Node<>(data);

        if (tail == null) { //empty list
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    //Remove From Head
    public T removeFromHead() {
        if (head == null) return null;

        T removed = head.data;
        head = head.next;

        if (head == null) { // list became empty
            tail = null;
        }

        size--;
        return removed;
    }

    //Remove From Tail
    public T removeFromTail() {
        if (head == null) return null;

        //Only one element
        if (head == tail) {
            T removed = head.data;
            head = tail = null;
            size--;
            return removed;
        }

        //Go to second-to-last node
        Node<T> current = head;
        while (current.next != tail) {
            current = current.next;
        }

        T removed = tail.data;
        tail = current;
        tail.next = null;

        size--;
        return removed;
    }

    //Find
    public boolean find(T data) {
        Node<T> current = head;

        while (current != null) {
            if ((data == null && current.data == null) ||
                (data != null && data.equals(current.data))) {
                return true;
            }
            current = current.next;
        }

        return false;
    }

    //Remove First Occurence
    public boolean removeFirstOccurrence(T data) {
        if (head == null) return false;

        //If head needs to be removed
        if ((data == null && head.data == null) ||
            (data != null && data.equals(head.data))) {
            removeFromHead();
            return true;
        }

        Node<T> current = head;

        while (current.next != null) {
            if ((data == null && current.next.data == null) ||
                (data != null && data.equals(current.next.data))) {

                //If removing tail
                if (current.next == tail) {
                    tail = current;
                }

                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }

        return false;
    }

    //Size
    public int size() {
        return size;
    }
}
