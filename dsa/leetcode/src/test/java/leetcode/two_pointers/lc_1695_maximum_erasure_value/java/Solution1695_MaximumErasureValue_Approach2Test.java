package leetcode.two_pointers.lc_1695_maximum_erasure_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1695_MaximumErasureValue_Approach2}.
 * Problem: Maximum Erasure Value - https://leetcode.com/problems/maximum-erasure-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1695_MaximumErasureValue_Approach2Test {

    private final Solution1695_MaximumErasureValue_Approach2 solution = new Solution1695_MaximumErasureValue_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,2,4,5,6]
        // Output: 17
        int[] nums = new int[]{4, 2, 4, 5, 6};
        int expected = 17;

        int actual = solution.maximumUniqueSubarray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,2,1,2,5,2,1,2,5]
        // Output: 8
        int[] nums = new int[]{5, 2, 1, 2, 5, 2, 1, 2, 5};
        int expected = 8;

        int actual = solution.maximumUniqueSubarray(nums);

        assertEquals(expected, actual);
    }
}
