package leetcode.arrays.lc_0164_maximum_gap.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0164_MaximumGap}.
 * Problem: Maximum Gap - https://leetcode.com/problems/maximum-gap/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0164_MaximumGapTest {

    private final Solution0164_MaximumGap solution = new Solution0164_MaximumGap();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,6,9,1]
        // Output: 3
        int[] nums = new int[]{3, 6, 9, 1};
        int expected = 3;

        int actual = solution.maximumGap(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10]
        // Output: 0
        int[] nums = new int[]{10};
        int expected = 0;

        int actual = solution.maximumGap(nums);

        assertEquals(expected, actual);
    }
}
