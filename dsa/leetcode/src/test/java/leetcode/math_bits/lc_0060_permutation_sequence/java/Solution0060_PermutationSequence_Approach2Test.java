package leetcode.math_bits.lc_0060_permutation_sequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0060_PermutationSequence_Approach2}.
 * Problem: Permutation Sequence - https://leetcode.com/problems/permutation-sequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0060_PermutationSequence_Approach2Test {

    private final Solution0060_PermutationSequence_Approach2 solution = new Solution0060_PermutationSequence_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, k = 3
        // Output: "213"
        int n = 3;
        int k = 3;
        String expected = "213";

        String actual = solution.getPermutation(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, k = 9
        // Output: "2314"
        int n = 4;
        int k = 9;
        String expected = "2314";

        String actual = solution.getPermutation(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, k = 1
        // Output: "123"
        int n = 3;
        int k = 1;
        String expected = "123";

        String actual = solution.getPermutation(n, k);

        assertEquals(expected, actual);
    }
}
