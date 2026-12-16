package leetcode.math_bits.lc_0477_total_hamming_distance.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0477_TotalHammingDistance}.
 * Problem: Total Hamming Distance - https://leetcode.com/problems/total-hamming-distance/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0477_TotalHammingDistanceTest {

    private final Solution0477_TotalHammingDistance solution = new Solution0477_TotalHammingDistance();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,14,2]
        // Output: 6
        int[] nums = new int[]{4, 14, 2};
        int expected = 6;

        int actual = solution.totalHammingDistance(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,14,4]
        // Output: 4
        int[] nums = new int[]{4, 14, 4};
        int expected = 4;

        int actual = solution.totalHammingDistance(nums);

        assertEquals(expected, actual);
    }
}
