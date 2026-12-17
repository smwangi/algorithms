package strings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StringNumbersTest {
    @Test
    void minimizesTheLeadingDigitWithoutAddingExtraDigits() {
        assertEquals(99, IsomorphicStrings.smallest(18));
        assertEquals(299, IsomorphicStrings.smallest(20));
        assertEquals(1_999_999_999, IsomorphicStrings.smallest(82));
        assertThrows(ArithmeticException.class, () -> IsomorphicStrings.smallest(83));
        assertThrows(IllegalArgumentException.class, () -> IsomorphicStrings.smallest(0));
    }

    @Test
    void removesLargerDigitsBeforeSmallerOnesAndKeepsTheRestInOrder() {
        assertEquals("1219", RemoveKDigits.removeKDigitsDeque("1432219", 3));
        assertEquals("12", RemoveKDigits.removeKDigitsDeque("1234", 2));
        assertEquals("200", RemoveKDigits.removeKDigitsDeque("10200", 1));
        assertEquals("0", RemoveKDigits.removeKDigitsDeque("10", 2));
    }

    @Test
    void stripsOnlyLeadingZeroesFromProducts() {
        MultiplyString multiplier = new MultiplyString();
        assertEquals("100", multiplier.multiply("0020", "05"));
        assertEquals("0", multiplier.multiply2("123", "00"));
    }

    @Test
    void findsSmallestBinaryDigitMultipleWithinEachReturnType() {
        assertEquals(1, IsomorphicStrings.findDivisibleNum(1));
        assertEquals(1001, IsomorphicStrings.findDivisibleNum(7));
        assertEquals(-1, IsomorphicStrings.findDivisibleNum(1 << 10));
        assertEquals(10_000_000_000L, IsomorphicStrings.smallestOneZeroMultiple(1 << 10));
        assertEquals(0L, IsomorphicStrings.smallestOneZeroMultiple(1 << 20));
    }

    @Test
    void countsSubtractionsEvenBeyondFloatingPointPrecision() {
        assertEquals(63, IsomorphicStrings.nonNegNumV("1" + "0".repeat(60) + "1"));
        assertEquals(0, IsomorphicStrings.nonNegNumV("000"));
    }

    @Test
    void nextPermutationCanChangeZeroAndMustIncreaseStrictly() {
        assertEquals(1210, IsomorphicStrings.next_number(1201));
        assertEquals(511, IsomorphicStrings.next_number(151));
        assertEquals(-1, IsomorphicStrings.next_number(7));
        assertEquals(-1, IsomorphicStrings.next_number(1_999_999_999));
    }
}
