package leetcode.two_pointers.lc_0870_advantage_shuffle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0870_AdvantageShuffle_Approach3}.
 * Problem: Advantage Shuffle - https://leetcode.com/problems/advantage-shuffle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0870_AdvantageShuffle_Approach3Test {

    private final Solution0870_AdvantageShuffle_Approach3 solution = new Solution0870_AdvantageShuffle_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [2,7,11,15], nums2 = [1,10,4,11]
        // Output: [2,11,7,15]
        int[] nums1 = new int[]{2, 7, 11, 15};
        int[] nums2 = new int[]{1, 10, 4, 11};
        int[] expected = new int[]{2, 11, 7, 15};

        int[] actual = solution.advantageCount(nums1, nums2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [12,24,8,32], nums2 = [13,25,32,11]
        // Output: [24,32,8,12]
        int[] nums1 = new int[]{12, 24, 8, 32};
        int[] nums2 = new int[]{13, 25, 32, 11};
        int[] expected = new int[]{24, 32, 8, 12};

        int[] actual = solution.advantageCount(nums1, nums2);

        assertArrayEquals(expected, actual);
    }
}
