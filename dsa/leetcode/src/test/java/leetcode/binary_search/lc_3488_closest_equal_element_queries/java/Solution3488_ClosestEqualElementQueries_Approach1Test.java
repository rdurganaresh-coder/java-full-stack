package leetcode.binary_search.lc_3488_closest_equal_element_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3488_ClosestEqualElementQueries_Approach1}.
 * Problem: Closest Equal Element Queries - https://leetcode.com/problems/closest-equal-element-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3488_ClosestEqualElementQueries_Approach1Test {

    private final Solution3488_ClosestEqualElementQueries_Approach1 solution = new Solution3488_ClosestEqualElementQueries_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,1,4,1,3,2], queries = [0,3,5]
        // Output: [2,-1,3]
        int[] nums = new int[]{1, 3, 1, 4, 1, 3, 2};
        int[] queries = new int[]{0, 3, 5};
        List<Integer> expected = List.of(2, -1, 3);

        List<Integer> actual = solution.solveQueries(nums, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4], queries = [0,1,2,3]
        // Output: [-1,-1,-1,-1]
        int[] nums = new int[]{1, 2, 3, 4};
        int[] queries = new int[]{0, 1, 2, 3};
        List<Integer> expected = List.of(-1, -1, -1, -1);

        List<Integer> actual = solution.solveQueries(nums, queries);

        assertEquals(expected, actual);
    }
}
