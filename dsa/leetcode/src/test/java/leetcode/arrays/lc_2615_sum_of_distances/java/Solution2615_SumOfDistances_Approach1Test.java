package leetcode.arrays.lc_2615_sum_of_distances.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2615_SumOfDistances_Approach1}.
 * Problem: Sum of Distances - https://leetcode.com/problems/sum-of-distances/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2615_SumOfDistances_Approach1Test {

    private final Solution2615_SumOfDistances_Approach1 solution = new Solution2615_SumOfDistances_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,1,1,2]
        // Output: [5,0,3,4,0]
        int[] nums = new int[]{1, 3, 1, 1, 2};
        long[] expected = new long[]{5L, 0L, 3L, 4L, 0L};

        long[] actual = solution.distance(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,5,3]
        // Output: [0,0,0]
        int[] nums = new int[]{0, 5, 3};
        long[] expected = new long[]{0L, 0L, 0L};

        long[] actual = solution.distance(nums);

        assertArrayEquals(expected, actual);
    }
}
