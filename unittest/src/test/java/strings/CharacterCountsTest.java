package strings;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CharacterCountsTest {
    @Test
    void consumesEachAnagramLetterOnlyOnce() {
        assertTrue(Anagram.isAnagram2("baba", "aabb"));
        assertFalse(Anagram.isAnagram2("aab", "abb"));
        assertTrue(Anagram.checkAnagram("abc", "abc"));
        assertFalse(Anagram.checkAnagram("aa", "ab"));
    }

    @Test
    void usesTheSameBucketForCountingAndChecking() {
        assertFalse(CheckPermutation.permutationCharCount("cat", "car"));
        assertTrue(CheckPermutation.permutationCharCount("Aλ ", " λA"));
        assertTrue(ValidAnagram.isAnagram2("Aλ", "λA"));
    }

    @Test
    void countsDuplicatesRegardlessOfCase() {
        assertEquals(2, CountingDuplicates.countingDuplicates("AAIic"));
    }

    @Test
    void noCharacterStartsAlreadySeen() {
        assertTrue(IsUnique.isUnique("\u0002λ"));
        assertFalse(IsUnique.isUnique("λaλ"));
    }

    @Test
    void comparesLargeFrequenciesByValue() {
        String input = "a".repeat(128) + "b".repeat(128);
        assertEquals(1, MinimumDeletionsToMakeCharFreqUnique.minDeletes(input));
    }

    @Test
    void allowsExactlyOneExceptionalFrequencyWhenRemovable() {
        assertEquals("YES", SherlockandValidString.isValid("aaabbcc"));
        assertEquals("YES", SherlockandValidString.isValid("abbbccc"));
        assertEquals("NO", SherlockandValidString.isValid("aaabbbcc"));
        assertEquals("NO", SherlockandValidString.isValid("aabbcd"));
    }

    @Test
    void printsTheDocumentedImpossibleRearrangement() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream capture = new PrintStream(output)) {
            System.setOut(capture);
            RearrangeChars.rearrangeStr("aaaabc");
        } finally {
            System.setOut(original);
        }
        assertEquals("Not Possible" + System.lineSeparator(), output.toString());
    }

    @Test
    void placesMostFrequentGroupsFirst() {
        assertEquals("bbbcca", SortCharacterByFrequency.frequencySort2("abccbb"));
    }
}
