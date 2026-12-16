package leetcode.two_pointers.lc_2465_number_of_distinct_averages.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2465_NumberOfDistinctAverages}.
 * Problem: Number of Distinct Averages - https://leetcode.com/problems/number-of-distinct-averages/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2465_NumberOfDistinctAveragesTest {

    private final Solution2465_NumberOfDistinctAverages solution = new Solution2465_NumberOfDistinctAverages();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,1,4,0,3,5]
        // Output: 2
        int[] nums = new int[]{4, 1, 4, 0, 3, 5};
        int expected = 2;

        int actual = solution.distinctAverages(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,100]
        // Output: 1
        int[] nums = new int[]{1, 100};
        int expected = 1;

        int actual = solution.distinctAverages(nums);

        assertEquals(expected, actual);
    }
}
