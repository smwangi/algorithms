package dynamicprogramming;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StaircaseTest {
    @Test
    void countsRoutesEndingWithAnExactJump() {
        NthStairCase stairs = new NthStairCase();
        assertEquals(2, stairs.getWays(2));
        assertEquals(5, stairs.getWays(4));
    }

    @Test
    void countsOnlyRoutesThatReachTheRequestedHeight() {
        assertEquals(3, StaircaseProblem.get_ways(4, new int[]{1, 3, 5}));
        assertEquals(0, StaircaseProblem.get_ways(5, new int[]{2, 4}));
        assertEquals(1, StaircaseProblem.get_ways(0, new int[]{2, 4}));
    }
}
