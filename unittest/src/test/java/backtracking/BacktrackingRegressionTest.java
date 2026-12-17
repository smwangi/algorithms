package backtracking;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BacktrackingRegressionTest {
    @Test
    void reusedCandidatesMustReduceTheRemainingDistanceToZero() {
        CombinationSum sums = new CombinationSum();
        int[] negatives = {-2, -3};
        assertEquals(List.of(List.of(-2, -2)), sums.combinationSum(negatives, -4));
        assertEquals(List.of(List.of(-2, -2)), sums.combinationSum2(negatives, -4));
        assertTrue(sums.combinationSum(new int[]{0, 2}, 3).isEmpty());
        assertTrue(sums.combinationSum2(new int[]{0, 2}, 3).isEmpty());
    }

    @Test
    void queensFromAnEarlierBoardDoNotBlockANewSolution() {
        BacktrackingCls.NQueens solver = new BacktrackingCls().new NQueens();
        assertTrue(solver.solveNQUtil(new int[4][4], 0));
        assertTrue(solver.solveNQUtil(new int[4][4], 0));
    }

    @Test
    void maximumIsSpecificToEachList() {
        MaxSubsequenceChars solver = new MaxSubsequenceChars();
        assertEquals(4, solver.maxLength(List.of("ab", "cd")));
        assertEquals(1, solver.maxLength(List.of("aa", "b")));
    }

    @Test
    void sudokuRequiresNineRowsOfNineDigitsOrDots() {
        char[][] grid = new char[9][9];
        for (char[] row : grid) {
            Arrays.fill(row, '.');
        }
        assertTrue(Sudoku.sudoku2(grid));
        grid[0][0] = '0';
        assertFalse(Sudoku.sudoku2(grid));
        assertFalse(Sudoku.sudoku2(new char[][]{{'.'}}));
    }

    @Test
    void emptyTowerNeedsNoRecursion() {
        assertDoesNotThrow(() -> TowerOfHanoi.towerOfHanoi(0, 'A', 'C', 'B'));
    }
}
