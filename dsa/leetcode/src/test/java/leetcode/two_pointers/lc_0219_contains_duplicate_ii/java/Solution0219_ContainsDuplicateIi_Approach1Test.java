package leetcode.two_pointers.lc_0219_contains_duplicate_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0219_ContainsDuplicateIi_Approach1}.
 * Problem: Contains Duplicate II - https://leetcode.com/problems/contains-duplicate-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0219_ContainsDuplicateIi_Approach1Test {

    private final Solution0219_ContainsDuplicateIi_Approach1 solution = new Solution0219_ContainsDuplicateIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,1], k = 3
        // Output: true
        int[] nums = new int[]{1, 2, 3, 1};
        int k = 3;
        boolean expected = true;

        boolean actual = solution.containsNearbyDuplicate(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,0,1,1], k = 1
        // Output: true
        int[] nums = new int[]{1, 0, 1, 1};
        int k = 1;
        boolean expected = true;

        boolean actual = solution.containsNearbyDuplicate(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,1,2,3], k = 2
        // Output: false
        int[] nums = new int[]{1, 2, 3, 1, 2, 3};
        int k = 2;
        boolean expected = false;

        boolean actual = solution.containsNearbyDuplicate(nums, k);

        assertEquals(expected, actual);
    }
}
