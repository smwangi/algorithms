package stacksqueues;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StackOperationsTest {
    @Test
    void onlyPopAdvancesTheLinkedStack() {
        StackLinkedList stack = new StackLinkedList();
        stack.push(10);
        Object first = stack.peek();
        stack.push(20);
        Object second = stack.peek();
        assertSame(second, stack.peek());
        stack.pop();
        assertSame(first, stack.peek());
        assertFalse(stack.isEmpty());
        stack.pop();
        assertTrue(stack.isEmpty());
    }

    @Test
    void poppingOneOfTwoMinimaKeepsTheOther() {
        MinStack stack = new MinStack();
        stack.push(5);
        stack.push(2);
        stack.push(2);
        stack.pop();
        assertEquals(2, stack.min());
        stack.pop();
        assertEquals(5, stack.min());
    }

    @Test
    void arrayVariantGrowsAndNeverReadsAPoppedMinimum() {
        MinStack stack = new MinStack();
        int capacity = stack.arr.length;
        for (int i = 0; i < capacity; i++) {
            stack.push2(i);
        }
        stack.push2(-1);
        assertEquals(-1, stack.getMin2());
        stack.pop2();
        assertEquals(0, stack.getMin2());
        for (int i = 0; i < capacity; i++) {
            stack.pop2();
        }
        assertThrows(EmptyStackException.class, stack::getMin2);
        assertThrows(EmptyStackException.class, stack::top2);
    }

    @Test
    void thirdVariantTracksItsOwnValuesAndMinima() {
        MinStack stack = new MinStack();
        stack.push3(7);
        stack.push3(-2);
        assertEquals(-2, stack.min3());
        assertEquals(-2, stack.pop3());
        assertEquals(7, stack.min3());
        assertEquals(7, stack.peek());
    }
}
