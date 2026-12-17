package queues;

/**
 * A fixed-capacity, first-in-first-out (FIFO) queue backed by an integer array.
 *
 * <p>Removing an element moves the front index rather than shifting the array.
 * Both indexes wrap back to zero after the last array position, allowing new
 * elements to reuse slots freed by earlier removals.
 *
 * <p>For example, with capacity 3, enqueueing 10, 20, and 30 fills the array.
 * Dequeueing 10 moves front to index 1. Enqueueing 40 then wraps rear to index 0:
 * the array is [40, 20, 30], but the FIFO order is still 20, 30, 40.
 *
 * <p>Front identifies the next element to remove; rear identifies the most
 * recently added element. Size distinguishes an empty queue from a full one.
 * Each queue operation takes O(1) time; storage takes O(capacity) space.
 */
public class CircularQueue {

    private int[] data;
    private final int capacity;
    private int front;
    private int rear;
    private int size;

    /**
     * Creates an empty queue with the given fixed capacity.
     *
     * @param capacity the number of array slots; zero creates an always-full queue
     * @throws NegativeArraySizeException if capacity is negative
     */
    public CircularQueue(int capacity) {
        data = new int[capacity];
        this.capacity = capacity;
        front = 0;
        rear = -1;
        size = 0;
    }

    /**
     * Adds a value after the current rear.
     *
     * @param value the value to add
     * @throws IllegalStateException if the queue is full
     */
    public void enqueue(int value) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full");
        }

        // Modulo wraps the index to zero when it reaches capacity.
        rear = (rear + 1) % capacity;
        data[rear] = value;
        size++;
    }

    /**
     * Removes the oldest value without shifting or clearing the array slots.
     * Size and the indexes determine which slots contain active elements.
     *
     * @return the removed value
     * @throws IllegalStateException if the queue is empty
     */
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        int value = data[front];
        front = (front + 1) % capacity;
        size--;
        return value;
    }

    /**
     * Returns the oldest value without removing it.
     *
     * @return the value at the front
     * @throws IllegalStateException if the queue is empty
     */
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        return data[front];
    }

    /**
     * Returns the oldest value, or -1 if empty.
     * Unlike {@link #peek()}, this does not throw for an empty queue.
     * A stored value of -1 cannot be distinguished from the empty sentinel.
     *
     * @return the front value, or -1 if empty
     */
    public int Front() {
        return isEmpty() ? -1 : data[front];
    }

    /**
     * Returns the newest value, or -1 if empty.
     *
     * @return the rear value, or -1 if empty
     */
    public int Rear() {
        return isEmpty() ? -1 : data[rear];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}