package leetcode.arrays.lc_1748_sum_of_unique_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1748_SumOfUniqueElements}.
 * Problem: Sum of Unique Elements - https://leetcode.com/problems/sum-of-unique-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1748_SumOfUniqueElementsTest {

    private final Solution1748_SumOfUniqueElements solution = new Solution1748_SumOfUniqueElements();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,2]
        // Output: 4
        int[] nums = new int[]{1, 2, 3, 2};
        int expected = 4;

        int actual = solution.sumOfUnique(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,1,1]
        // Output: 0
        int[] nums = new int[]{1, 1, 1, 1, 1};
        int expected = 0;

        int actual = solution.sumOfUnique(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4,5]
        // Output: 15
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int expected = 15;

        int actual = solution.sumOfUnique(nums);

        assertEquals(expected, actual);
    }
}
