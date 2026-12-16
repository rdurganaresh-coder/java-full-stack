package leetcode.trees.lc_3245_alternating_groups_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3245_AlternatingGroupsIii}.
 * Problem: Alternating Groups III - https://leetcode.com/problems/alternating-groups-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3245_AlternatingGroupsIiiTest {

    private final Solution3245_AlternatingGroupsIii solution = new Solution3245_AlternatingGroupsIii();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  colors = [0,1,1,0,1], queries = [[2,1,0],[1,4]]
        // Output: [2]
        int[] colors = new int[]{0, 1, 1, 0, 1};
        int[][] queries = new int[][]{{2, 1, 0}, {1, 4}};
        List<Integer> expected = List.of(2);

        List<Integer> actual = solution.numberOfAlternatingGroups(colors, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  colors = [0,0,1,0,1,1], queries = [[1,3],[2,3,0],[1,5]]
        // Output: [2,0]
        int[] colors = new int[]{0, 0, 1, 0, 1, 1};
        int[][] queries = new int[][]{{1, 3}, {2, 3, 0}, {1, 5}};
        List<Integer> expected = List.of(2, 0);

        List<Integer> actual = solution.numberOfAlternatingGroups(colors, queries);

        assertEquals(expected, actual);
    }
}
