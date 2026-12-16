package leetcode.math_bits.lc_0989_add_to_array_form_of_integer.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0989_AddToArrayFormOfInteger}.
 * Problem: Add to Array-Form of Integer - https://leetcode.com/problems/add-to-array-form-of-integer/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0989_AddToArrayFormOfIntegerTest {

    private final Solution0989_AddToArrayFormOfInteger solution = new Solution0989_AddToArrayFormOfInteger();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = [1,2,0,0], k = 34
        // Output: [1,2,3,4]
        int[] A = new int[]{1, 2, 0, 0};
        int K = 34;
        List<Integer> expected = List.of(1, 2, 3, 4);

        List<Integer> actual = solution.addToArrayForm(A, K);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = [2,7,4], k = 181
        // Output: [4,5,5]
        int[] A = new int[]{2, 7, 4};
        int K = 181;
        List<Integer> expected = List.of(4, 5, 5);

        List<Integer> actual = solution.addToArrayForm(A, K);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = [2,1,5], k = 806
        // Output: [1,0,2,1]
        int[] A = new int[]{2, 1, 5};
        int K = 806;
        List<Integer> expected = List.of(1, 0, 2, 1);

        List<Integer> actual = solution.addToArrayForm(A, K);

        assertEquals(expected, actual);
    }
}
