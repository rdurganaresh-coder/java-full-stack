package leetcode.trees.lc_3187_peaks_in_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3187_PeaksInArray}.
 * Problem: Peaks in Array - https://leetcode.com/problems/peaks-in-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3187_PeaksInArrayTest {

    private final Solution3187_PeaksInArray solution = new Solution3187_PeaksInArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,4,2,5], queries = [[2,3,4],[1,0,4]]
        // Output: [0]
        int[] nums = new int[]{3, 1, 4, 2, 5};
        int[][] queries = new int[][]{{2, 3, 4}, {1, 0, 4}};
        List<Integer> expected = List.of(0);

        List<Integer> actual = solution.countOfPeaks(nums, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,1,4,2,1,5], queries = [[2,2,4],[1,0,2],[1,0,4]]
        // Output: [0,1]
        int[] nums = new int[]{4, 1, 4, 2, 1, 5};
        int[][] queries = new int[][]{{2, 2, 4}, {1, 0, 2}, {1, 0, 4}};
        List<Integer> expected = List.of(0, 1);

        List<Integer> actual = solution.countOfPeaks(nums, queries);

        assertEquals(expected, actual);
    }
}
