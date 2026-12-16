package leetcode.arrays.lc_1296_divide_array_in_sets_of_k_consecutive_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1296_DivideArrayInSetsOfKConsecutiveNumbers}.
 * Problem: Divide Array in Sets of K Consecutive Numbers - https://leetcode.com/problems/divide-array-in-sets-of-k-consecutive-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1296_DivideArrayInSetsOfKConsecutiveNumbersTest {

    private final Solution1296_DivideArrayInSetsOfKConsecutiveNumbers solution = new Solution1296_DivideArrayInSetsOfKConsecutiveNumbers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,3,4,4,5,6], k = 4
        // Output: true
        int[] nums = new int[]{1, 2, 3, 3, 4, 4, 5, 6};
        int k = 4;
        boolean expected = true;

        boolean actual = solution.isPossibleDivide(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,2,1,2,3,4,3,4,5,9,10,11], k = 3
        // Output: true
        int[] nums = new int[]{3, 2, 1, 2, 3, 4, 3, 4, 5, 9, 10, 11};
        int k = 3;
        boolean expected = true;

        boolean actual = solution.isPossibleDivide(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4], k = 3
        // Output: false
        int[] nums = new int[]{1, 2, 3, 4};
        int k = 3;
        boolean expected = false;

        boolean actual = solution.isPossibleDivide(nums, k);

        assertEquals(expected, actual);
    }
}
