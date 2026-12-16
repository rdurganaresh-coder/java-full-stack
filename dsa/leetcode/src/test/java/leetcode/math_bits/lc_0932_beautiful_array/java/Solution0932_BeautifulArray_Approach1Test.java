package leetcode.math_bits.lc_0932_beautiful_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0932_BeautifulArray_Approach1}.
 * Problem: Beautiful Array - https://leetcode.com/problems/beautiful-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0932_BeautifulArray_Approach1Test {

    private final Solution0932_BeautifulArray_Approach1 solution = new Solution0932_BeautifulArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4
        // Output: [2,1,4,3]
        int N = 4;
        int[] expected = new int[]{2, 1, 4, 3};

        int[] actual = solution.beautifulArray(N);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5
        // Output: [3,1,2,5,4]
        int N = 5;
        int[] expected = new int[]{3, 1, 2, 5, 4};

        int[] actual = solution.beautifulArray(N);

        assertArrayEquals(expected, actual);
    }
}
