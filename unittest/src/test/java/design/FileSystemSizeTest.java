package design;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FileSystemSizeTest {
    @Test
    void byteTotalMatchesTheSumOfFileSizesWithoutCountingEntries() {
        assertEquals(600, FileSystem.FileSystemTest.diskUsage(new FileSystem().fileSystem()));
    }

    @Test
    void distinguishesMissingEntriesFromEmptyFiles() {
        assertThrows(NoSuchElementException.class, () -> FileSystem.FileSystemTest.getSize(99));
    }
}
