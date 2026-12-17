package math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class NumberAlgorithmsTest {
    @ParameterizedTest
    @CsvSource({"19, true", "2, false", "1, true"})
    void followsTheDigitSquareChain(int n, boolean expected) {
        assertEquals(expected, new HappyNumber().isHappy2(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {Integer.MIN_VALUE, -1, 0, 1})
    void numbersBelowTwoAreNotPrime(int n) {
        assertFalse(PrimeNumberCounter.isPrime(n));
        assertEquals(0, CountPrimes.countPrime(n));
    }

    @ParameterizedTest
    @CsvSource({"2000000000, 2", "-120, -21", "1534236469, 0", "-2147483648, 0"})
    void checksOverflowAfterReversing(int input, int expected) {
        assertEquals(expected, ReverseInteger.reverse(input));
    }

    @Test
    void squaresLargeCandidatesWithoutWrapping() {
        assertEquals(46_340, SquareRoot.floorSqrt(Integer.MAX_VALUE));
        assertEquals(46_340.95f, SqrtPrecision.squareRoot(Integer.MAX_VALUE, 2));
        assertEquals(3.1622f, SqrtPrecision.squareRoot(10, 4));
        assertEquals(2f, SqrtPrecision.squareRoot(4, 20));
        assertEquals(-1, FindNextPerfectSquare.findNextSquare(10_000_000_000_000_001L));
        assertEquals(10_000_000_200_000_001L, FindNextPerfectSquare.findNextSquare(10_000_000_000_000_000L));
    }

    @Test
    void distinguishesIntermediateFromFinalOverflow() {
        assertEquals(1_250_025_000, NthTermOfSeries.term2(50_000));
        assertFalse(TriangularNum.isTriangular(Integer.MAX_VALUE));
        assertThrows(ArithmeticException.class, () -> NthTermOfSeries.term(65_536));
        assertThrows(ArithmeticException.class, () -> Product1toN.product1toN(13));
    }
}
