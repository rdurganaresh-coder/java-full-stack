package leetcode.binary_search.lc_0287_find_the_duplicate_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0287_FindTheDuplicateNumber_Approach2}.
 * Problem: Find the Duplicate Number - https://leetcode.com/problems/find-the-duplicate-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0287_FindTheDuplicateNumber_Approach2Test {

    private final Solution0287_FindTheDuplicateNumber_Approach2 solution = new Solution0287_FindTheDuplicateNumber_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,4,2,2]
        // Output: 2
        int[] nums = new int[]{1, 3, 4, 2, 2};
        int expected = 2;

        int actual = solution.findDuplicate(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,1,3,4,2]
        // Output: 3
        int[] nums = new int[]{3, 1, 3, 4, 2};
        int expected = 3;

        int actual = solution.findDuplicate(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,3,3,3,3]
        // Output: 3
        int[] nums = new int[]{3, 3, 3, 3, 3};
        int expected = 3;

        int actual = solution.findDuplicate(nums);

        assertEquals(expected, actual);
    }
}
