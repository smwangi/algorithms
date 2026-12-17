package design;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ImplementIteratorTest {
    @Test
    void nextSignalsExhaustionOnEmptyAndConsumedLists() {
        MyList<Integer> list = new MyList<>();
        assertThrows(NoSuchElementException.class, list.iterator()::next);
        list.add(8);
        Iterator<Integer> iterator = list.iterator();
        assertEquals(8, iterator.next());
        assertThrows(NoSuchElementException.class, iterator::next);
    }
}
