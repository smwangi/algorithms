package queues;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class QueueTest {
    @Test
    void circularQueueReusesTheFirstSlotWithoutChangingRemovalOrder() {
        CircularQueue queue = new CircularQueue(2);
        queue.enqueue(10);
        queue.enqueue(20);
        assertTrue(queue.isFull());
        assertThrows(IllegalStateException.class, () -> queue.enqueue(30));
        assertEquals(10, queue.dequeue());
        queue.enqueue(30);
        assertEquals(20, queue.peek());
        assertEquals(30, queue.Rear());
        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
        assertTrue(queue.isEmpty());
        assertThrows(IllegalStateException.class, queue::dequeue);
    }

    @Test
    void linkedQueueCanBeRefilledAfterRemovingTheLastItem() {
        LinkedQueue<String> queue = new LinkedQueue<>();
        queue.enqueue("first");
        queue.enqueue("second");
        assertEquals("first", queue.dequeue());
        assertEquals("second", queue.dequeue());
        assertTrue(queue.isEmpty());
        assertThrows(NoSuchElementException.class, queue::peek);
        queue.enqueue("third");
        assertEquals("third", queue.peek());
        assertEquals("third", queue.dequeue());
    }
}
