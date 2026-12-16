package leetcode.trees.lc_0421_maximum_xor_of_two_numbers_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0421_MaximumXorOfTwoNumbersInAnArray}.
 * Problem: Maximum XOR of Two Numbers in an Array - https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0421_MaximumXorOfTwoNumbersInAnArrayTest {

    private final Solution0421_MaximumXorOfTwoNumbersInAnArray solution = new Solution0421_MaximumXorOfTwoNumbersInAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,10,5,25,2,8]
        // Output: 28
        int[] nums = new int[]{3, 10, 5, 25, 2, 8};
        int expected = 28;

        int actual = solution.findMaximumXOR(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [14,70,53,83,49,91,36,80,92,51,66,70]
        // Output: 127
        int[] nums = new int[]{14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70};
        int expected = 127;

        int actual = solution.findMaximumXOR(nums);

        assertEquals(expected, actual);
    }
}
