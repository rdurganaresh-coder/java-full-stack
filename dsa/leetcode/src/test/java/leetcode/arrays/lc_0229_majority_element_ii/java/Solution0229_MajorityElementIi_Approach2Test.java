package leetcode.arrays.lc_0229_majority_element_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0229_MajorityElementIi_Approach2}.
 * Problem: Majority Element II - https://leetcode.com/problems/majority-element-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0229_MajorityElementIi_Approach2Test {

    private final Solution0229_MajorityElementIi_Approach2 solution = new Solution0229_MajorityElementIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,3]
        // Output: [3]
        int[] nums = new int[]{3, 2, 3};
        List<Integer> expected = List.of(3);

        List<Integer> actual = solution.majorityElement(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1]
        // Output: [1]
        int[] nums = new int[]{1};
        List<Integer> expected = List.of(1);

        List<Integer> actual = solution.majorityElement(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2]
        // Output: [1,2]
        int[] nums = new int[]{1, 2};
        List<Integer> expected = List.of(1, 2);

        List<Integer> actual = solution.majorityElement(nums);

        assertEquals(expected, actual);
    }
}
