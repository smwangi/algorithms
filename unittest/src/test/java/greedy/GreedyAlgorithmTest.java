package greedy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreedyAlgorithmTest {
    @Test
    void omitsExactlyOneNegativeBeforeMultiplicationCanOverflow() {
        assertEquals(-50_000, GreedyAlgorithm.minProductSubset(new int[]{-50_000, -50_000}, 2));
        assertEquals(-2_000_000_000, GreedyAlgorithm.minProductSubset(new int[]{-4, -2, 500_000_000, 0}, 4));
    }
}
