package leetcode.arrays.lc_2780_minimum_index_of_a_valid_split.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2780_MinimumIndexOfAValidSplit_Approach1}.
 * Problem: Minimum Index of a Valid Split - https://leetcode.com/problems/minimum-index-of-a-valid-split/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2780_MinimumIndexOfAValidSplit_Approach1Test {

    private final Solution2780_MinimumIndexOfAValidSplit_Approach1 solution = new Solution2780_MinimumIndexOfAValidSplit_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,2,2]
        // Output: 2
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 2, 2));
        int expected = 2;

        int actual = solution.minimumIndex(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,3,1,1,1,7,1,2,1]
        // Output: 4
        List<Integer> nums = new ArrayList<>(List.of(2, 1, 3, 1, 1, 1, 7, 1, 2, 1));
        int expected = 4;

        int actual = solution.minimumIndex(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,3,3,3,7,2,2]
        // Output: -1
        List<Integer> nums = new ArrayList<>(List.of(3, 3, 3, 3, 7, 2, 2));
        int expected = -1;

        int actual = solution.minimumIndex(nums);

        assertEquals(expected, actual);
    }
}
