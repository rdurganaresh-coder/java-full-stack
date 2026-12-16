package leetcode.math_bits.lc_0927_three_equal_parts.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0927_ThreeEqualParts}.
 * Problem: Three Equal Parts - https://leetcode.com/problems/three-equal-parts/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0927_ThreeEqualPartsTest {

    private final Solution0927_ThreeEqualParts solution = new Solution0927_ThreeEqualParts();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,0,1,0,1]
        // Output: [0,3]
        int[] arr = new int[]{1, 0, 1, 0, 1};
        int[] expected = new int[]{0, 3};

        int[] actual = solution.threeEqualParts(arr);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,1,0,1,1]
        // Output: [-1,-1]
        int[] arr = new int[]{1, 1, 0, 1, 1};
        int[] expected = new int[]{-1, -1};

        int[] actual = solution.threeEqualParts(arr);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [1,1,0,0,1]
        // Output: [0,2]
        int[] arr = new int[]{1, 1, 0, 0, 1};
        int[] expected = new int[]{0, 2};

        int[] actual = solution.threeEqualParts(arr);

        assertArrayEquals(expected, actual);
    }
}
