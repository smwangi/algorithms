package strings;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StringWindowTest {
    @Test
    void findsOverlappingAnagramsAfterANonmatchingFirstWindow() {
        List<Integer> matches = List.of(1, 2, 3);
        assertEquals(matches, Anagram.findAnagrams("cabab", "ab"));
        assertEquals(matches, FindAnagrams.findAnagrams("cabab", "ab"));
        assertEquals(List.of(), Anagram.findAnagrams(null, "a"));
        assertEquals(List.of(), FindAnagrams.findAnagrams(null, "a"));
    }

    @Test
    void minimumWindowRequiresEveryCopyOfRepeatedLetters() {
        assertEquals("aabd", MinWindowString.minWindowString("aabdccdbcacd", "aad"));
        assertEquals("dae", MinWindowString.minWindowString("aaabaaddae", "aed"));
        assertEquals("", MinWindowString.minWindowString("ab", "aa"));
    }

    @Test
    void shortestWindowIncludesTheLastRequiredCharacter() {
        char[] letters = {'x', 'y', 'z'};
        assertEquals("zyx", SmallestSubStringOfAllCharacters.getShortestUniqueSubstring(letters, "xyyzyzyx"));
        assertEquals("xayz", SmallestSubStringOfAllCharacters.getShortestUniqueSubstring(letters, "xxayz"));
    }

    @Test
    void uniqueWindowStartsAfterThePreviousCopy() {
        assertEquals("wke", LongestNonRepeatingCharStr.getUniqueCharacterSubstring("pwwkew"));
        assertEquals(3, LongestNonRepeatingCharStr.lengthOfLongestSubstring("λabλ"));
        assertEquals(3, LongestNonRepeatingCharStr.lengthOfLongestSubstring2("λabλ"));
    }

    @Test
    void limitsDistinctCharactersEvenOutsideAscii() {
        assertEquals("λλ", LongestSubStrKDistinctChars.findLongestSubstring("aλλb", 1));
        assertEquals("", LongestSubStrKDistinctChars.findLongestSubstring("", 1));
    }

    @Test
    void emptyInputsHaveNoCommonPrefixOrIncreasingRun() {
        assertEquals("", LongestCommonPrefix.findLCP(List.of()));
        assertEquals("", LongestCommonPrefix.findLCPStr(List.of()));
        assertEquals("", LongestCommonPrefix.commonPrefix(new String[0], 0, -1));
        assertEquals(0, new LongestCommonPrefix().findLengthOfLCIS2(new int[0]));
    }
}
