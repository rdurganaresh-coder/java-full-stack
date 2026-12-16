package leetcode.math_bits.lc_2364_count_number_of_bad_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2364_CountNumberOfBadPairs_Approach3}.
 * Problem: Count Number of Bad Pairs - https://leetcode.com/problems/count-number-of-bad-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2364_CountNumberOfBadPairs_Approach3Test {

    private final Solution2364_CountNumberOfBadPairs_Approach3 solution = new Solution2364_CountNumberOfBadPairs_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,1,3,3]
        // Output: 5
        int[] nums = new int[]{4, 1, 3, 3};
        long expected = 5L;

        long actual = solution.countBadPairs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5]
        // Output: 0
        int[] nums = new int[]{1, 2, 3, 4, 5};
        long expected = 0L;

        long actual = solution.countBadPairs(nums);

        assertEquals(expected, actual);
    }
}
