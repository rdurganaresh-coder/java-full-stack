package leetcode.heaps.lc_0675_cut_off_trees_for_golf_event.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0675_CutOffTreesForGolfEvent_Approach1}.
 * Problem: Cut Off Trees for Golf Event - https://leetcode.com/problems/cut-off-trees-for-golf-event/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0675_CutOffTreesForGolfEvent_Approach1Test {

    private final Solution0675_CutOffTreesForGolfEvent_Approach1 solution = new Solution0675_CutOffTreesForGolfEvent_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  forest = [[1,2,3],[0,0,4],[7,6,5]]
        // Output: 6
        List<List<Integer>> forest = new ArrayList<>(List.of(List.of(1, 2, 3), List.of(0, 0, 4), List.of(7, 6, 5)));
        int expected = 6;

        int actual = solution.cutOffTree(forest);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  forest = [[1,2,3],[0,0,0],[7,6,5]]
        // Output: -1
        List<List<Integer>> forest = new ArrayList<>(List.of(List.of(1, 2, 3), List.of(0, 0, 0), List.of(7, 6, 5)));
        int expected = -1;

        int actual = solution.cutOffTree(forest);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  forest = [[2,3,4],[0,0,5],[8,7,6]]
        // Output: 6
        List<List<Integer>> forest = new ArrayList<>(List.of(List.of(2, 3, 4), List.of(0, 0, 5), List.of(8, 7, 6)));
        int expected = 6;

        int actual = solution.cutOffTree(forest);

        assertEquals(expected, actual);
    }
}
