package stacksqueues;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class QueueOperationsTest {
    @Test
    void linkedQueueAppendsAfterExistingElementsAndCanBeReused() {
        ImplementQueue.QueueImp queue = new ImplementQueue().new QueueImp();
        queue.enqueue(4);
        queue.enqueue(5);
        assertEquals(4, queue.dequeue());
        queue.enqueue(6);
        assertEquals(5, queue.dequeue());
        assertEquals(6, queue.dequeue());
        assertNull(queue.last);
        queue.enqueue(7);
        assertEquals(7, queue.dequeue());
    }

    @Test
    void linkedQueueConnectsBothNodesPassedToTheConstructor() {
        ImplementQueue.QueueImp queue = new ImplementQueue().new QueueImp(
                new ImplementQueue.Node(1), new ImplementQueue.Node(2));
        assertEquals(1, queue.dequeue());
        assertEquals(2, queue.dequeue());
    }

    @Test
    void arrayQueueReusesTheSlotFreedByDequeue() {
        new ArrayQueue(2);
        ArrayQueue.enqueue(1);
        ArrayQueue.enqueue(2);
        ArrayQueue.dequeue();
        ArrayQueue.enqueue(3);
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(output);
            ArrayQueue.display();
        } finally {
            System.setOut(original);
        }
        assertEquals(" 2 <-- 3 <--", bytes.toString(StandardCharsets.UTF_8));
    }
}
