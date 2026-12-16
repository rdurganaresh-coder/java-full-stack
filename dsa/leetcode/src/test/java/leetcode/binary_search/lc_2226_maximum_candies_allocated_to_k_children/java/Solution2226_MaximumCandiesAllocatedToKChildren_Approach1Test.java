package leetcode.binary_search.lc_2226_maximum_candies_allocated_to_k_children.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2226_MaximumCandiesAllocatedToKChildren_Approach1}.
 * Problem: Maximum Candies Allocated to K Children - https://leetcode.com/problems/maximum-candies-allocated-to-k-children/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2226_MaximumCandiesAllocatedToKChildren_Approach1Test {

    private final Solution2226_MaximumCandiesAllocatedToKChildren_Approach1 solution = new Solution2226_MaximumCandiesAllocatedToKChildren_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  candies = [5,8,6], k = 3
        // Output: 5
        int[] candies = new int[]{5, 8, 6};
        long k = 3L;
        int expected = 5;

        int actual = solution.maximumCandies(candies, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  candies = [2,5], k = 11
        // Output: 0
        int[] candies = new int[]{2, 5};
        long k = 11L;
        int expected = 0;

        int actual = solution.maximumCandies(candies, k);

        assertEquals(expected, actual);
    }
}
