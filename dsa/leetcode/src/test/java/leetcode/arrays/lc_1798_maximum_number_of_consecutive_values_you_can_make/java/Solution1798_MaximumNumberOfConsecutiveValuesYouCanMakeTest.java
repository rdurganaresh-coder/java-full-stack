package leetcode.arrays.lc_1798_maximum_number_of_consecutive_values_you_can_make.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake}.
 * Problem: Maximum Number of Consecutive Values You Can Make - https://leetcode.com/problems/maximum-number-of-consecutive-values-you-can-make/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1798_MaximumNumberOfConsecutiveValuesYouCanMakeTest {

    private final Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake solution = new Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coins = [1,3]
        // Output: 2
        int[] coins = new int[]{1, 3};
        int expected = 2;

        int actual = solution.getMaximumConsecutive(coins);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coins = [1,1,1,4]
        // Output: 8
        int[] coins = new int[]{1, 1, 1, 4};
        int expected = 8;

        int actual = solution.getMaximumConsecutive(coins);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  coins = [1,4,10,3,1]
        // Output: 20
        int[] coins = new int[]{1, 4, 10, 3, 1};
        int expected = 20;

        int actual = solution.getMaximumConsecutive(coins);

        assertEquals(expected, actual);
    }
}
