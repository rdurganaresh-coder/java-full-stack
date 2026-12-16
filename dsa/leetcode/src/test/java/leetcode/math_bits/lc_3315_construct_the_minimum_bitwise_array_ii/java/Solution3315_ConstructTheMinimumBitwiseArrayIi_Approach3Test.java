package leetcode.math_bits.lc_3315_construct_the_minimum_bitwise_array_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3}.
 * Problem: Construct the Minimum Bitwise Array II - https://leetcode.com/problems/construct-the-minimum-bitwise-array-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3Test {

    private final Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3 solution = new Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,5,7]
        // Output: [-1,1,4,3]
        List<Integer> nums = new ArrayList<>(List.of(2, 3, 5, 7));
        int[] expected = new int[]{-1, 1, 4, 3};

        int[] actual = solution.minBitwiseArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [11,13,31]
        // Output: [9,12,15]
        List<Integer> nums = new ArrayList<>(List.of(11, 13, 31));
        int[] expected = new int[]{9, 12, 15};

        int[] actual = solution.minBitwiseArray(nums);

        assertArrayEquals(expected, actual);
    }
}
