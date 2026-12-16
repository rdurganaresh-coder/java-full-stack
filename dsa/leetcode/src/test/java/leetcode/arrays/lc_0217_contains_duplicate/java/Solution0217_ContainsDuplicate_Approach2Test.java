package leetcode.arrays.lc_0217_contains_duplicate.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0217_ContainsDuplicate_Approach2}.
 * Problem: Contains Duplicate - https://leetcode.com/problems/contains-duplicate/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0217_ContainsDuplicate_Approach2Test {

    private final Solution0217_ContainsDuplicate_Approach2 solution = new Solution0217_ContainsDuplicate_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,1]
        // Output: true
        int[] nums = new int[]{1, 2, 3, 1};
        boolean expected = true;

        boolean actual = solution.containsDuplicate(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: false
        int[] nums = new int[]{1, 2, 3, 4};
        boolean expected = false;

        boolean actual = solution.containsDuplicate(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,1,3,3,4,3,2,4,2]
        // Output: true
        int[] nums = new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        boolean expected = true;

        boolean actual = solution.containsDuplicate(nums);

        assertEquals(expected, actual);
    }
}
