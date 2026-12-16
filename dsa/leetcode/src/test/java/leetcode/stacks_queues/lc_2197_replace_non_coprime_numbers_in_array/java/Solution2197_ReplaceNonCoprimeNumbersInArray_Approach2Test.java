package leetcode.stacks_queues.lc_2197_replace_non_coprime_numbers_in_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2}.
 * Problem: Replace Non-Coprime Numbers in Array - https://leetcode.com/problems/replace-non-coprime-numbers-in-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2Test {

    private final Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2 solution = new Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [6,4,3,2,7,6,2]
        // Output: [12,7,6]
        int[] nums = new int[]{6, 4, 3, 2, 7, 6, 2};
        List<Integer> expected = List.of(12, 7, 6);

        List<Integer> actual = solution.replaceNonCoprimes(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,1,1,3,3,3]
        // Output: [2,1,1,3]
        int[] nums = new int[]{2, 2, 1, 1, 3, 3, 3};
        List<Integer> expected = List.of(2, 1, 1, 3);

        List<Integer> actual = solution.replaceNonCoprimes(nums);

        assertEquals(expected, actual);
    }
}
