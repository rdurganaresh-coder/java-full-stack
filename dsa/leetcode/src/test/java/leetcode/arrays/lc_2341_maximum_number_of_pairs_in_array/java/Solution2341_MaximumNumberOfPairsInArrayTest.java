package leetcode.arrays.lc_2341_maximum_number_of_pairs_in_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2341_MaximumNumberOfPairsInArray}.
 * Problem: Maximum Number of Pairs in Array - https://leetcode.com/problems/maximum-number-of-pairs-in-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2341_MaximumNumberOfPairsInArrayTest {

    private final Solution2341_MaximumNumberOfPairsInArray solution = new Solution2341_MaximumNumberOfPairsInArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,2,1,3,2,2]
        // Output: [3,1]
        int[] nums = new int[]{1, 3, 2, 1, 3, 2, 2};
        int[] expected = new int[]{3, 1};

        int[] actual = solution.numberOfPairs(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1]
        // Output: [1,0]
        int[] nums = new int[]{1, 1};
        int[] expected = new int[]{1, 0};

        int[] actual = solution.numberOfPairs(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0]
        // Output: [0,1]
        int[] nums = new int[]{0};
        int[] expected = new int[]{0, 1};

        int[] actual = solution.numberOfPairs(nums);

        assertArrayEquals(expected, actual);
    }
}
