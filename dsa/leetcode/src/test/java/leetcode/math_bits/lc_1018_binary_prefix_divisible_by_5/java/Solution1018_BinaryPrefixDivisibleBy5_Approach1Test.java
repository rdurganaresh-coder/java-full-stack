package leetcode.math_bits.lc_1018_binary_prefix_divisible_by_5.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1018_BinaryPrefixDivisibleBy5_Approach1}.
 * Problem: Binary Prefix Divisible By 5 - https://leetcode.com/problems/binary-prefix-divisible-by-5/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1018_BinaryPrefixDivisibleBy5_Approach1Test {

    private final Solution1018_BinaryPrefixDivisibleBy5_Approach1 solution = new Solution1018_BinaryPrefixDivisibleBy5_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,1]
        // Output: [true,false,false]
        int[] nums = new int[]{0, 1, 1};
        List<Boolean> expected = List.of(true, false, false);

        List<Boolean> actual = solution.prefixesDivBy5(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1]
        // Output: [false,false,false]
        int[] nums = new int[]{1, 1, 1};
        List<Boolean> expected = List.of(false, false, false);

        List<Boolean> actual = solution.prefixesDivBy5(nums);

        assertEquals(expected, actual);
    }
}
