package backtracking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WordSearchTests {

    private final char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
    };

    @ParameterizedTest(name = "\"{0}\" exists: {1}")
    @CsvSource({
            "ABCCED, true",
            "SEE,    true",
            "ABCB,   false",  // can't reuse a cell
            "A,      true",
            "XYZ,    false",
            "ASADFBCCEESE, true"
    })
    void findsWordInGrid(String word, boolean expected) {
        assertEquals(expected, WordSearch.exists(board, word));
    }

    @Test
    void hashIsALiteralCharacterNotAVisitedMarker() {
        assertFalse(WordSearch.exists(new char[][]{{'A', 'B'}}, "AB#"));
        assertTrue(WordSearch.exists(new char[][]{{'A', 'B', '#'}}, "AB#"));
        assertFalse(WordSearch.exists(new char[0][], "A"));
    }
}
