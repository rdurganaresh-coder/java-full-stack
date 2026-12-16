package leetcode.heaps.lc_2343_query_kth_smallest_trimmed_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2343_QueryKthSmallestTrimmedNumber}.
 * Problem: Query Kth Smallest Trimmed Number - https://leetcode.com/problems/query-kth-smallest-trimmed-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2343_QueryKthSmallestTrimmedNumberTest {

    private final Solution2343_QueryKthSmallestTrimmedNumber solution = new Solution2343_QueryKthSmallestTrimmedNumber();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = ["102","473","251","814"], queries = [[1,1],[2,3],[4,2],[1,2]]
        // Output: [2,2,1,0]
        String[] nums = new String[]{"102", "473", "251", "814"};
        int[][] queries = new int[][]{{1, 1}, {2, 3}, {4, 2}, {1, 2}};
        int[] expected = new int[]{2, 2, 1, 0};

        int[] actual = solution.smallestTrimmedNumbers(nums, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = ["24","37","96","04"], queries = [[2,1],[2,2]]
        // Output: [3,0]
        String[] nums = new String[]{"24", "37", "96", "04"};
        int[][] queries = new int[][]{{2, 1}, {2, 2}};
        int[] expected = new int[]{3, 0};

        int[] actual = solution.smallestTrimmedNumbers(nums, queries);

        assertArrayEquals(expected, actual);
    }
}
