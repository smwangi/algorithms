package strings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StringTransformationsTest {
    @Test
    void rotationsMustMatchOnBothSidesOfTheCut() {
        assertFalse(StringRotation.checkRotation("abcd", "bdca"));
        assertFalse(StringRotation.isRotated("abcd", "dabx"));
        assertFalse(StringRotation.isRotated("abcd", "abdc"));
        assertTrue(StringRotation.isRotated("aab", "aba"));
        assertTrue(StringRotation.isRotated("", ""));
    }

    @Test
    void negativeShiftWrapsWithinEachAlphabet() {
        assertEquals("Zz!", CeaserCipher.encrypt("Aa!", -1).toString());
    }

    @Test
    void returnsNoMissingLetterWhenThereIsNoGap() {
        assertEquals(' ', MissingLetter.findMissingLetter2("abc".toCharArray()));
    }

    @Test
    void reversesCharactersWithoutRecursingOnTheWholeString() {
        assertEquals("dcba", ReverseString.reverseRecursively("abcd"));
        assertEquals("Eba", new VowelReverse().reverseVowels("abE"));
    }

    @Test
    void reversesWordsWithPreservedOrCleanedSeparators() {
        assertEquals("two  one", ReverseString.reverse2("one  two"));
        assertEquals("two\tone", ReverseWordInString.reverseWordsInString("one\ttwo"));
        assertEquals("two one", ReverseWordInString.reverseWords("one  two"));
    }

    @Test
    void keepsTheOriginalOrderAfterCascadingPairRemovals() {
        assertEquals("ca", new StrRemoveAdjacentDups().removeDuplicates("abbaca"));
    }

    @Test
    void emptyStringHasNoRuns() {
        assertEquals("", RunLenEncoding.runLengthEncoding(""));
    }

    @Test
    void translatesOnlyWordsAndPreservesSeparators() {
        String input = "Pig,  2 cats!";
        String expected = "igPay,  2 atscay!";
        assertEquals(expected, SimplePigLatin.pigIt(input));
        assertEquals(expected, SimplePigLatin.pigIt1(input));
        assertEquals(expected, SimplePigLatin.pigIt2(input));
        assertEquals(expected, SimplePigLatin.pigIt3(input));
    }

    @Test
    void shortestWordDoesNotCountEmptySeparators() {
        assertEquals(2, ShortestWord.shortestWord("  this   is\tfine "));
        assertEquals(2, ShortestWord.findShort("  this   is\tfine "));
    }
}
