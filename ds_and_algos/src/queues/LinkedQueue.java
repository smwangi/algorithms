package queues;

import java.util.NoSuchElementException;

public class LinkedQueue<T> {

    private static class Node<T> {
        T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public void enqueue(T value) {
        Node<T> newNode = new Node<>(value);

        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }

        T value = head.value;
        head = head.next;
        size--;

        // After the last removal there is no tail to append to. The next enqueue starts a new chain.
        if (head == null) {
            tail = null;
        }

        return value;
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }

        return head.value;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}