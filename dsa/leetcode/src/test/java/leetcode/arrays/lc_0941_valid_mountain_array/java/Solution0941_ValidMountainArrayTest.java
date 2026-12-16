package leetcode.arrays.lc_0941_valid_mountain_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0941_ValidMountainArray}.
 * Problem: Valid Mountain Array - https://leetcode.com/problems/valid-mountain-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0941_ValidMountainArrayTest {

    private final Solution0941_ValidMountainArray solution = new Solution0941_ValidMountainArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [2,1]
        // Output: false
        int[] arr = new int[]{2, 1};
        boolean expected = false;

        boolean actual = solution.validMountainArray(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [3,5,5]
        // Output: false
        int[] arr = new int[]{3, 5, 5};
        boolean expected = false;

        boolean actual = solution.validMountainArray(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [0,3,2,1]
        // Output: true
        int[] arr = new int[]{0, 3, 2, 1};
        boolean expected = true;

        boolean actual = solution.validMountainArray(arr);

        assertEquals(expected, actual);
    }
}
