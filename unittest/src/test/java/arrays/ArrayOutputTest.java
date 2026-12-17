package arrays;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.ResourceLock;
import org.junit.jupiter.api.parallel.Resources;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ResourceLock(Resources.SYSTEM_OUT)
class ArrayOutputTest {

    private static String outputOf(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream capture = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            action.run();
        } finally {
            System.setOut(original);
        }
        return bytes.toString(StandardCharsets.UTF_8).trim();
    }

    @Test
    void secondLargestIgnoresUnusedTournamentSlots() {
        assertEquals("-7", outputOf(() -> SecondLargest.findSecondLargest(2, new int[]{-7, -3})));
        assertEquals("-3", outputOf(() -> SecondLargest.findSecondLargest(5, new int[]{-7, -3, -8, -1, -5})));
    }

    @Test
    void unsortedRegionExpandsPastBothInversions() {
        int[] values = {1, 4, 6, 3, 5, 7};
        assertTrue(outputOf(() -> MinLenUnsortedArr.printUnsorted(values, values.length)).endsWith("1 and 4"));
        assertTrue(outputOf(() -> MinLenUnsortedArr.printUnsorted(new int[]{1, 1}, 2)).contains("already sorted"));
    }

    @Test
    void printsOnlyThePairContainingTheLargestValue() {
        int[] values = {20, 50, 40, 25, 30, 10};
        assertEquals("1=5", outputOf(() -> PairWithGivenSum.pairWithGivenSum(values, 90)));
        assertEquals("0=1", outputOf(() -> PairWithGivenSum.pairWithGivenSum(new int[]{30, 30}, 90)));
    }

    @Test
    void wrapsNeitherPairSumsNorDistances() {
        int[] values = {Integer.MAX_VALUE, 1};
        assertEquals("Count of pairs is 0",
                outputOf(() -> CountPairsGivenSum.getPairsCount(values, Integer.MIN_VALUE)));
        assertEquals("1 and 1", outputOf(() ->
                ClosestPairofSortedArrays.closestPair(new int[]{1, Integer.MAX_VALUE}, new int[]{1}, 0)));
    }

    @Test
    void noZeroSumTripletWhenTheTrueSumIsTwoToTheThirtySecond() {
        int[] values = {Integer.MAX_VALUE, Integer.MAX_VALUE, 2};
        assertEquals("Not exists", outputOf(() -> TripletSumZero.findTriplets(values)));
        assertEquals("No Triplet Found", outputOf(() -> TripletSumZero.findTriplets2(values)));
        assertEquals("No Triplet Found", outputOf(() -> TripletSumZero.findTriplets3(values)));
    }

    @Test
    void rotationOfAnEmptyArrayPrintsNoElements() {
        assertEquals("", outputOf(() -> RotateArrKtimes.rightRotate(new int[0], 0, 4)));
    }

    @Test
    @ResourceLock("java.lang.System.in")
    void negativeLeftShiftIsARightShift() {
        InputStream original = System.in;
        try {
            System.setIn(new ByteArrayInputStream("3 1 2 3 -1".getBytes(StandardCharsets.UTF_8)));
            assertTrue(outputOf(() -> ArrayLeftShift.main(new String[0])).endsWith("3 1 2"));
        } finally {
            System.setIn(original);
        }
    }

    @Test
    void pythagoreanTriplesAreSideLengthsRatherThanSquares() {
        assertTrue(outputOf(() -> PythagoreanTripples.main(new String[0])).contains("Triplets 3, 4, 5"));
    }
}
