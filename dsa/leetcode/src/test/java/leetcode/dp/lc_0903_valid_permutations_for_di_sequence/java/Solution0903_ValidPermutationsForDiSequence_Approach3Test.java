package leetcode.dp.lc_0903_valid_permutations_for_di_sequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0903_ValidPermutationsForDiSequence_Approach3}.
 * Problem: Valid Permutations for DI Sequence - https://leetcode.com/problems/valid-permutations-for-di-sequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0903_ValidPermutationsForDiSequence_Approach3Test {

    private final Solution0903_ValidPermutationsForDiSequence_Approach3 solution = new Solution0903_ValidPermutationsForDiSequence_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "DID"
        // Output: 5
        String S = "DID";
        int expected = 5;

        int actual = solution.numPermsDISequence(S);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "D"
        // Output: 1
        String S = "D";
        int expected = 1;

        int actual = solution.numPermsDISequence(S);

        assertEquals(expected, actual);
    }
}
