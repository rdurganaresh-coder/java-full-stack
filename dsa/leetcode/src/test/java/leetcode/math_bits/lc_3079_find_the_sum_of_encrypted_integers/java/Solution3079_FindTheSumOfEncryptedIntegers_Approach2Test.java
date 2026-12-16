package leetcode.math_bits.lc_3079_find_the_sum_of_encrypted_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3079_FindTheSumOfEncryptedIntegers_Approach2}.
 * Problem: Find the Sum of Encrypted Integers - https://leetcode.com/problems/find-the-sum-of-encrypted-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3079_FindTheSumOfEncryptedIntegers_Approach2Test {

    private final Solution3079_FindTheSumOfEncryptedIntegers_Approach2 solution = new Solution3079_FindTheSumOfEncryptedIntegers_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3]
        // Output: 6
        int[] nums = new int[]{1, 2, 3};
        int expected = 6;

        int actual = solution.sumOfEncryptedInt(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,21,31]
        // Output: 66
        int[] nums = new int[]{10, 21, 31};
        int expected = 66;

        int actual = solution.sumOfEncryptedInt(nums);

        assertEquals(expected, actual);
    }
}
