package leetcode.arrays.lc_0169_majority_element.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0169_MajorityElement_Approach1}.
 * Problem: Majority Element - https://leetcode.com/problems/majority-element/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0169_MajorityElement_Approach1Test {

    private final Solution0169_MajorityElement_Approach1 solution = new Solution0169_MajorityElement_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,3]
        // Output: 3
        int[] nums = new int[]{3, 2, 3};
        int expected = 3;

        int actual = solution.majorityElement(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,1,1,1,2,2]
        // Output: 2
        int[] nums = new int[]{2, 2, 1, 1, 1, 2, 2};
        int expected = 2;

        int actual = solution.majorityElement(nums);

        assertEquals(expected, actual);
    }
}
