package leetcode.backtracking.lc_1238_circular_permutation_in_binary_representation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1238_CircularPermutationInBinaryRepresentation_Approach3}.
 * Problem: Circular Permutation in Binary Representation - https://leetcode.com/problems/circular-permutation-in-binary-representation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1238_CircularPermutationInBinaryRepresentation_Approach3Test {

    private final Solution1238_CircularPermutationInBinaryRepresentation_Approach3 solution = new Solution1238_CircularPermutationInBinaryRepresentation_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, start = 3
        // Output: [3,2,0,1]
        int n = 2;
        int start = 3;
        List<Integer> expected = List.of(3, 2, 0, 1);

        List<Integer> actual = solution.circularPermutation(n, start);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, start = 2
        // Output: [2,6,7,5,4,0,1,3]
        int n = 3;
        int start = 2;
        List<Integer> expected = List.of(2, 6, 7, 5, 4, 0, 1, 3);

        List<Integer> actual = solution.circularPermutation(n, start);

        assertEquals(expected, actual);
    }
}
