package leetcode.two_pointers.lc_1471_the_k_strongest_values_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1471_TheKStrongestValuesInAnArray}.
 * Problem: The k Strongest Values in an Array - https://leetcode.com/problems/the-k-strongest-values-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1471_TheKStrongestValuesInAnArrayTest {

    private final Solution1471_TheKStrongestValuesInAnArray solution = new Solution1471_TheKStrongestValuesInAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,2,3,4,5], k = 2
        // Output: [5,1]
        int[] arr = new int[]{1, 2, 3, 4, 5};
        int k = 2;
        int[] expected = new int[]{5, 1};

        int[] actual = solution.getStrongest(arr, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,1,3,5,5], k = 2
        // Output: [5,5]
        int[] arr = new int[]{1, 1, 3, 5, 5};
        int k = 2;
        int[] expected = new int[]{5, 5};

        int[] actual = solution.getStrongest(arr, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [6,7,11,7,6,8], k = 5
        // Output: [11,8,6,6,7]
        int[] arr = new int[]{6, 7, 11, 7, 6, 8};
        int k = 5;
        int[] expected = new int[]{11, 8, 6, 6, 7};

        int[] actual = solution.getStrongest(arr, k);

        assertArrayEquals(expected, actual);
    }
}
