package interviews;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class InterviewExercisesTest {
    @Test
    void countsOnlySplitsWhereAllFourSumsAgree() {
        assertEquals(2, MSCodilityFeb172021.soln(new int[] {4, -1, 0, 3}, new int[] {-2, 5, 0, 3}));
        assertEquals(0, MSCodilityFeb172021.soln(new int[] {1, 1}, new int[] {1, 2}));
    }

    @ParameterizedTest
    @CsvSource({"ababa, 4", "aaa, 1", "bbbb, 3", "aa, 0", "aaba, 2", "aaaa, 0"})
    void countsTwoDifferentCutPositions(String s, int expected) {
        assertEquals(expected, Toptal.solution(s));
    }

    @ParameterizedTest
    @CsvSource({"ABBBCCDDCCC, 3, 5", "AAAAAAAAAAABXXAAAAAAAAAA, 3, 3", "ABCD, 4, 0",
            "ABCA, 0, 4", "AAAB, 1, 2", "BAAA, 1, 2", "AAAAABAAAAA, 1, 3"})
    void compressesAdjacentRunsAfterDeletion(String s, int k, int expected) {
        assertEquals(expected, Toptal.solution2(s, k));
    }

    @Test
    void ranksCaseInsensitiveMentionsOncePerReviewAndBreaksTiesAlphabetically() {
        String[] reviews = new String[128];
        Arrays.fill(reviews, "Zoo zoo! APPLE.");
        assertEquals(List.of("apple", "zoo"), AmazonTopKFreqWords.topKWords(reviews, new String[] {"Zoo", "apple"}, 2));
    }

    @ParameterizedTest
    @ValueSource(strings = {"POP", "3 POP", "3 +", "3 1 -", "5 BAD", "2147483647 1 +", "9999999999"})
    void stackProgramsCannotInheritValuesFromEarlierPrograms(String invalid) {
        SafCom machine = new SafCom();
        assertEquals(7, machine.solution("9 13 20 -"));
        assertEquals(-1, machine.solution(invalid));
    }
}
