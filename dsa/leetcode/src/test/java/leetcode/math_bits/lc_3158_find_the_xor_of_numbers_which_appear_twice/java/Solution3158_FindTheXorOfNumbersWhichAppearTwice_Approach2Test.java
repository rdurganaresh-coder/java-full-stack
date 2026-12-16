package leetcode.math_bits.lc_3158_find_the_xor_of_numbers_which_appear_twice.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach2}.
 * Problem: Find the XOR of Numbers Which Appear Twice - https://leetcode.com/problems/find-the-xor-of-numbers-which-appear-twice/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach2Test {

    private final Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach2 solution = new Solution3158_FindTheXorOfNumbersWhichAppearTwice_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1,3]
        // Output: 1
        int[] nums = new int[]{1, 2, 1, 3};
        int expected = 1;

        int actual = solution.duplicateNumbersXOR(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3]
        // Output: 0
        int[] nums = new int[]{1, 2, 3};
        int expected = 0;

        int actual = solution.duplicateNumbersXOR(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,2,1]
        // Output: 3
        int[] nums = new int[]{1, 2, 2, 1};
        int expected = 3;

        int actual = solution.duplicateNumbersXOR(nums);

        assertEquals(expected, actual);
    }
}
