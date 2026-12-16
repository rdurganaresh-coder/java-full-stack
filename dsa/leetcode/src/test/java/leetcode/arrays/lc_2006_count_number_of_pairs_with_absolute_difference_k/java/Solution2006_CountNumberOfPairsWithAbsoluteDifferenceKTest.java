package leetcode.arrays.lc_2006_count_number_of_pairs_with_absolute_difference_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2006_CountNumberOfPairsWithAbsoluteDifferenceK}.
 * Problem: Count Number of Pairs With Absolute Difference K - https://leetcode.com/problems/count-number-of-pairs-with-absolute-difference-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2006_CountNumberOfPairsWithAbsoluteDifferenceKTest {

    private final Solution2006_CountNumberOfPairsWithAbsoluteDifferenceK solution = new Solution2006_CountNumberOfPairsWithAbsoluteDifferenceK();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,2,1], k = 1
        // Output: 4
        int[] nums = new int[]{1, 2, 2, 1};
        int k = 1;
        int expected = 4;

        int actual = solution.countKDifference(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3], k = 3
        // Output: 0
        int[] nums = new int[]{1, 3};
        int k = 3;
        int expected = 0;

        int actual = solution.countKDifference(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,2,1,5,4], k = 2
        // Output: 3
        int[] nums = new int[]{3, 2, 1, 5, 4};
        int k = 2;
        int expected = 3;

        int actual = solution.countKDifference(nums, k);

        assertEquals(expected, actual);
    }
}
